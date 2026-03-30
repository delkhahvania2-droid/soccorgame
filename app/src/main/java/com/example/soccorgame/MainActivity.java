package com.example.soccorgame;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import java.util.stream.Collectors;

// Main Activity demonstrating all assignment requirements
public class MainActivity extends AppCompatActivity {

    private EditText searchBar;
    private Button sortButton, filterButton, iterateButton;
    private TabLayout tabLayout;
    private TextView outputTextView;
    private DataProvider dataProvider;
    private int currentTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        searchBar = findViewById(R.id.searchBar);
        sortButton = findViewById(R.id.sortButton);
        filterButton = findViewById(R.id.filterButton);
        iterateButton = findViewById(R.id.iterateButton);
        tabLayout = findViewById(R.id.tabLayout);
        outputTextView = findViewById(R.id.outputTextView);

        // Initialize data provider
        dataProvider = new DataProvider();

        // Display initial teams
        displayTeams();

        //  Display lists of soccer teams, players, and matches
        // Tab selection listener using lambda expression
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                if (currentTab == 0) {
                    displayTeams();
                } else if (currentTab == 1) {
                    displayPlayers();
                } else if (currentTab == 2) {
                    displayMatches();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Search functionality with TextWatcher
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // sorting of data using lambda-based comparators
        // the sort button with lambda Comparator expressions
        sortButton.setOnClickListener(v -> {
            if (currentTab == 0) {
                // LAMBDA COMPARATOR 1: Sort teams by name
                List<Team> teams = dataProvider.createSampleTeams();
                teams.sort((t1, t2) -> t1.getName().compareTo(t2.getName()));
                displaySortedTeams(teams);
            } else if (currentTab == 1) {
                // LAMBDA COMPARATOR 2: Sort players by name
                List<Player> players = dataProvider.createSamplePlayers();
                players.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));
                displaySortedPlayers(players);
            } else if (currentTab == 2) {
                // LAMBDA COMPARATOR 3: Sort matches by home team
                List<Match> matches = dataProvider.createSampleMatches();
                matches.sort((m1, m2) -> m1.getHomeTeam().compareTo(m2.getHomeTeam()));
                displaySortedMatches(matches);
            }
        });

        // filtering capabilities with again lambda expressions
        // Filter button with lambda filtering
        filterButton.setOnClickListener(v -> {
            if (currentTab == 0) {
                // LAMBDA FILTER 1: Filter teams by league using streams
                List<Team> laLigaTeams = dataProvider.createSampleTeams()
                        .stream()
                        .filter(team -> team.getLeague().equalsIgnoreCase("La Liga"))
                        .collect(Collectors.toList());
                displayFilteredTeams(laLigaTeams, "La Liga");
            } else if (currentTab == 1) {
                // LAMBDA FILTER 2: Filter players by position using streams
                List<Player> forwards = dataProvider.createSamplePlayers()
                        .stream()
                        .filter(player -> player.getPosition().equalsIgnoreCase("Forward"))
                        .collect(Collectors.toList());
                displayFilteredPlayers(forwards, "Forward");
            } else if (currentTab == 2) {
                // LAMBDA FILTER 3: Filter matches by team using streams
                List<Match> bayernMatches = dataProvider.createSampleMatches()
                        .stream()
                        .filter(match -> match.getHomeTeam().equalsIgnoreCase("Bayern Munich"))
                        .collect(Collectors.toList());
                displayFilteredMatches(bayernMatches, "Bayern Munich");
            }
        });

        // custom iterators for data traversal requirement
        // Iterate button with custom iterator
        iterateButton.setOnClickListener(v -> {
            if (currentTab == 0) {
                // CUSTOM ITERATOR: TeamIterator for traversing teams
                List<Team> teams = dataProvider.createSampleTeams();
                demonstrateTeamIterator(teams);
            } else if (currentTab == 1) {
                // LAMBDA ITERATION: forEach with lambda for players
                List<Player> players = dataProvider.createSamplePlayers();
                demonstratePlayerIteration(players);
            } else if (currentTab == 2) {
                // STREAM API: map and forEach for matches
                List<Match> matches = dataProvider.createSampleMatches();
                demonstrateMatchIteration(matches);
            }
        });
    }

    //display section

    // Display all teams
    private void displayTeams() {
        List<Team> teams = dataProvider.createSampleTeams();
        StringBuilder output = new StringBuilder();
        output.append("========== TEAMS LIST ==========\n");
        output.append("Total Teams: ").append(teams.size()).append("\n\n");

        // Display each team using lambda forEach
        teams.forEach(team ->
                output.append(String.format("%-25s | %-15s | %s\n",
                        team.getName(),
                        team.getCountry(),
                        team.getLeague()))
        );

        outputTextView.setText(output.toString());
    }

    // Display all players
    private void displayPlayers() {
        List<Player> players = dataProvider.createSamplePlayers();
        StringBuilder output = new StringBuilder();
        output.append("========== PLAYERS LIST ==========\n");
        output.append("Total Players: ").append(players.size()).append("\n\n");

        // Display each player using lambda forEach
        players.forEach(player ->
                output.append(String.format("%-20s | %-12s | %s\n",
                        player.getName(),
                        player.getPosition(),
                        player.getTeam()))
        );
//allows the user to see the list of players
        outputTextView.setText(output.toString());
    }

    // Display all matches
    private void displayMatches() {
        List<Match> matches = dataProvider.createSampleMatches();
        StringBuilder output = new StringBuilder();
        output.append("========== MATCHES LIST ==========\n");
        output.append("Total Matches: ").append(matches.size()).append("\n\n");

        // Display each match using lambda forEach
        //kind of a shorter version of a for loop
        matches.forEach(match ->
                output.append(String.format("%-20s vs %-20s | Score: %s\n",
                        match.getHomeTeam(),
                        match.getAwayTeam(),
                        match.getScore()))
        );

        outputTextView.setText(output.toString());
    }

    // sorted section

    // Display sorted teams (lambda comparator used)
    private void displaySortedTeams(List<Team> teams) {
        StringBuilder output = new StringBuilder();
        output.append("========== TEAMS (SORTED BY NAME) ==========\n");
        output.append("Total Teams: ").append(teams.size()).append("\n\n");

        teams.forEach(team ->
                output.append(String.format("%-25s | %-15s | %s\n",
                        team.getName(),
                        team.getCountry(),
                        team.getLeague()))
        );

        outputTextView.setText(output.toString());
    }

    // display sorted players (lambda comparator)
    private void displaySortedPlayers(List<Player> players) {
        StringBuilder output = new StringBuilder();
        output.append("========== PLAYERS (SORTED BY NAME) ==========\n");
        output.append("Total Players: ").append(players.size()).append("\n\n");

        players.forEach(player ->
                output.append(String.format("%-20s | %-12s | %s\n",
                        player.getName(),
                        player.getPosition(),
                        player.getTeam()))
        );

        outputTextView.setText(output.toString());
    }

    // Display sorted matches (lambda comparator used)
    private void displaySortedMatches(List<Match> matches) {
        StringBuilder output = new StringBuilder();
        output.append("========== MATCHES (SORTED BY TEAM) ==========\n");
        output.append("Total Matches: ").append(matches.size()).append("\n\n");

        matches.forEach(match ->
                output.append(String.format("%-20s vs %-20s | Score: %s\n",
                        match.getHomeTeam(),
                        match.getAwayTeam(),
                        match.getScore()))
        );

        outputTextView.setText(output.toString());
    }

    //filters

    // Display filtered teams (lambda filter used)
    private void displayFilteredTeams(List<Team> teams, String filterType) {
        StringBuilder output = new StringBuilder();
        output.append("========== TEAMS (FILTERED BY ").append(filterType.toUpperCase()).append(") ==========\n");
        output.append("Matching Teams: ").append(teams.size()).append("\n\n");

        if (teams.isEmpty()) {
            output.append("No teams found matching filter.\n");
        } else {
            teams.forEach(team ->
                    output.append(String.format("%-25s | %-15s | %s\n",
                            team.getName(),
                            team.getCountry(),
                            team.getLeague()))
            );
        }

        outputTextView.setText(output.toString());
    }

    // Display filtered players (lambda filter used)
    private void displayFilteredPlayers(List<Player> players, String filterType) {
        StringBuilder output = new StringBuilder();
        output.append("========== PLAYERS (FILTERED BY ").append(filterType.toUpperCase()).append(") ==========\n");
        output.append("Matching Players: ").append(players.size()).append("\n\n");

        if (players.isEmpty()) {
            output.append("No players found matching filter.\n");
        } else {
            players.forEach(player ->
                    output.append(String.format("%-20s | %-12s | %s\n",
                            player.getName(),
                            player.getPosition(),
                            player.getTeam()))
            );
        }

        outputTextView.setText(output.toString());
    }

    // Display filtered matches (lambda filter used)
    private void displayFilteredMatches(List<Match> matches, String filterTeam) {
        StringBuilder output = new StringBuilder();
        output.append("========== MATCHES (FILTERED BY ").append(filterTeam.toUpperCase()).append(") ==========\n");
        output.append("Matching Matches: ").append(matches.size()).append("\n\n");

        if (matches.isEmpty()) {
            output.append("No matches found for this team.\n");
        } else {
            matches.forEach(match ->
                    output.append(String.format("%-20s vs %-20s | Score: %s\n",
                            match.getHomeTeam(),
                            match.getAwayTeam(),
                            match.getScore()))
            );
        }

        outputTextView.setText(output.toString());
    }


    // Demonstrate custom TeamIterator
    private void demonstrateTeamIterator(List<Team> teams) {
        StringBuilder output = new StringBuilder();
        output.append("========== TEAMS (CUSTOM ITERATOR) ==========\n");
        output.append("Using TeamIterator for traversal:\n\n");

        // Use custom iterator to traverse teams
        TeamIterator iterator = new TeamIterator(teams);
        int count = 1;
//starting from one for reasonable listing output
        while (iterator.hasNext()) {
            Team team = iterator.next();
            output.append(count).append(". ").append(team.getName())
                    .append(" (").append(team.getCountry()).append(")\n");
            count++;
        }

        output.append("\nTotal teams iterated: ").append(teams.size());
        outputTextView.setText(output.toString());
    }

    // Demonstrate player iteration with lambda forEach
    private void demonstratePlayerIteration(List<Player> players) {
        StringBuilder output = new StringBuilder();
        output.append("========== PLAYERS (LAMBDA FOREACH) ==========\n");
        output.append("Using forEach lambda expression:\n\n");

        // Use lambda forEach to iterate players
        players.forEach(player ->
                output.append("- ").append(player.getName())
                        .append(" (").append(player.getPosition()).append(")")
                        .append(" at ").append(player.getTeam()).append("\n")
        );

        outputTextView.setText(output.toString());
    }

    // Demonstrate match iteration with streams
    private void demonstrateMatchIteration(List<Match> matches) {
        StringBuilder output = new StringBuilder();
        output.append("========== MATCHES (STREAM ITERATION) ==========\n");
        output.append("Using stream().map() lambda expression:\n\n");

        // Use streams with map lambda to iterate matches
        matches.stream()
                .map(match -> String.format("- %s vs %s (%s)\n",
                        match.getHomeTeam(),
                        match.getAwayTeam(),
                        match.getScore()))
                .forEach(output::append);

        outputTextView.setText(output.toString());
    }

    // Search/filter data by query
    //takes query String
    //show all data if nothing is searched
    private void filterData(String query) {
        if (query.isEmpty()) {
            if (currentTab == 0) displayTeams();
            else if (currentTab == 1) displayPlayers();
            else if (currentTab == 2) displayMatches();
        } else {
            if (currentTab == 0) {
                // LAMBDA FILTER: Search teams by name
                List<Team> filtered = dataProvider.createSampleTeams()
                        .stream()
                        .filter(team -> team.getName().toLowerCase().contains(query.toLowerCase()))
                        .collect(Collectors.toList());
                displayFilteredTeams(filtered, "Search: " + query);
            } else if (currentTab == 1) {
                // LAMBDA FILTER: Search players by name
                List<Player> filtered = dataProvider.createSamplePlayers()
                        .stream()
                        .filter(player -> player.getName().toLowerCase().contains(query.toLowerCase()))
                        .collect(Collectors.toList());
                displayFilteredPlayers(filtered, "Search: " + query);
            } else if (currentTab == 2) {
                // LAMBDA FILTER: Search matches by team name
                List<Match> filtered = dataProvider.createSampleMatches()
                        .stream()
                        .filter(match -> match.getHomeTeam().toLowerCase().contains(query.toLowerCase()) ||
                                match.getAwayTeam().toLowerCase().contains(query.toLowerCase()))
                        .collect(Collectors.toList());
                displayFilteredMatches(filtered, "Search: " + query);
            }
        }
    }
}