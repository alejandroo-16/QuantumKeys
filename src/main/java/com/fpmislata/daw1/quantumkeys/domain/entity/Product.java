package com.fpmislata.daw1.quantumkeys.domain.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Product {
    private int id, gameScore;
    private String name;
    private String gameDeveloper, gameDistributor, pictureGame, pictureDeveloper, gameDescription,
            minimunRequirements, recommendedRequirements, pictureGameplay;

    private double originalPrice, discountedPrice;
    private LocalDate releaseDate;
    List<Platform> platforms = new ArrayList<>();
    List<Genre> genres = new ArrayList<>();

    public Product() {
    }

    public Product(int id, int gameScore, String name, String gameDeveloper, String gameDistributor, String pictureGame,
            String pictureDeveloper, String gameDescription, String minimunRequirements,
            String recommendedRequirements, double originalPrice, double discountedPrice, LocalDate releaseDate,
            String pictureGameplay) {
        this.id = id;
        this.gameScore = gameScore;
        this.name = name;
        this.gameDeveloper = gameDeveloper;
        this.gameDistributor = gameDistributor;
        this.pictureGame = pictureGame;
        this.pictureDeveloper = pictureDeveloper;
        this.gameDescription = gameDescription;
        this.minimunRequirements = minimunRequirements;
        this.recommendedRequirements = recommendedRequirements;
        this.originalPrice = originalPrice;
        this.discountedPrice = discountedPrice;
        this.releaseDate = releaseDate;
        this.pictureGameplay = pictureGameplay;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGameScore() {
        return gameScore;
    }

    public void setGameScore(int gameScore) {
        this.gameScore = gameScore;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGameDeveloper() {
        return gameDeveloper;
    }

    public void setGameDeveloper(String gameDeveloper) {
        this.gameDeveloper = gameDeveloper;
    }

    public String getGameDistributor() {
        return gameDistributor;
    }

    public void setGameDistributor(String gameDistributor) {
        this.gameDistributor = gameDistributor;
    }

    public String getPictureGame() {
        return pictureGame;
    }

    public void setPictureGame(String pictureGame) {
        this.pictureGame = pictureGame;
    }

    public String getPictureDeveloper() {
        return pictureDeveloper;
    }

    public void setPictureDeveloper(String pictureDeveloper) {
        this.pictureDeveloper = pictureDeveloper;
    }

    public String getGameDescription() {
        return gameDescription;
    }

    public void setGameDescription(String gameDescription) {
        this.gameDescription = gameDescription;
    }

    public List<Platform> getPlatforms() {
        return platforms;
    }

    public void setPlatforms(List<Platform> platforms) {
        this.platforms = platforms;
    }

    public String getMinimunRequirements() {
        return minimunRequirements;
    }

    public void setMinimunRequirements(String minimunRequirements) {
        this.minimunRequirements = minimunRequirements;
    }

    public String getRecommendedRequirements() {
        return recommendedRequirements;
    }

    public void setRecommendedRequirements(String recommendedRequirements) {
        this.recommendedRequirements = recommendedRequirements;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(double originalPrice) {
        this.originalPrice = (originalPrice >= 0) ? originalPrice : 0;
    }

    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice) {
        this.discountedPrice = (discountedPrice >= 0 && discountedPrice < originalPrice) ? discountedPrice : 0;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public List<Genre> getGenres() {
        return genres;
    }

    public void setGenres(List<Genre> genres) {
        this.genres = genres;
    }

    public String getPictureGameplay() {
        return pictureGameplay;
    }

    public void setPictureGameplay(String pictureGameplay) {
        this.pictureGameplay = pictureGameplay;
    }

}
