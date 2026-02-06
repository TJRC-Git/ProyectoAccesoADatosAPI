/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.movieapi.ui;

/**
 *
 * @author tonij
 */

import org.bson.Document;
import org.json.JSONObject;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import org.example.movieapi.dao.MovieMongoDAO;

public class MovieCardPanel extends JPanel {

    public MovieCardPanel(JSONObject movie) {

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(200, 340));
        setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        try {
            String poster = movie.optString("poster_path");
            if (!poster.equals("null")) {
                URL url = new URL("https://image.tmdb.org/t/p/w500" + poster);
                Image img = ImageIO.read(url)
                        .getScaledInstance(180, 260, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(img));
            }
        } catch (Exception ignored) {}

        JLabel titleLabel = new JLabel(movie.getString("title"), JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JButton addButton = new JButton("Agregar");

        addButton.addActionListener(e -> {
            Document doc = new Document("_id", movie.getInt("id"))
                    .append("title", movie.getString("title"))
                    .append("releaseDate", movie.optString("release_date"))
                    .append("rating", movie.optDouble("vote_average"))
                    .append("poster", movie.optString("poster_path"));

            new MovieMongoDAO().insert(doc);
            addButton.setEnabled(false);
        });

        add(imageLabel, BorderLayout.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        add(addButton, BorderLayout.SOUTH);
    }
}
