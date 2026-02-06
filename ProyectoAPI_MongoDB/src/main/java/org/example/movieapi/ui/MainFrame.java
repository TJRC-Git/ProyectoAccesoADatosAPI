/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.movieapi.ui;

/**
 *
 * @author tonij
 */

import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import org.example.movieapi.api.TMDBApiClient;

public class MainFrame extends JFrame {

    private JTextField searchField;
    private JPanel resultsPanel;

    public MainFrame() {

        setTitle("Movie Finder - TMDB");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        searchField = new JTextField(25);
        JButton searchButton = new JButton("Buscar");

        searchButton.addActionListener(e -> searchMovies());

        topPanel.add(new JLabel("Película:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        resultsPanel = new JPanel(new GridLayout(0, 4, 10, 10));
        JScrollPane scrollPane = new JScrollPane(resultsPanel);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void searchMovies() {

        resultsPanel.removeAll();

        List<JSONObject> movies =
                TMDBApiClient.searchMovies(searchField.getText());

        for (JSONObject movie : movies) {
            resultsPanel.add(new MovieCardPanel(movie));
        }

        resultsPanel.revalidate();
        resultsPanel.repaint();
    }
}