package com.fpmislata.daw1.quantumkeys.domain.entity;

import java.time.LocalDate;

public class Product {
    private int id, gameScore;
    private String name, gameDeveloper, gameDistributor, pictureGame, pictureDeveloper, gameDescription, platformName,
            minimunRequirements, recommendedRequirements;
    private double originalPrice, discountedPrice;
    private LocalDate fechaLanzamiento;

    public Product() {
    }

    public Product(int id, int gameScore, String name, String gameDeveloper, String gameDistributor, String pictureGame,
            String pictureDeveloper, String gameDescription, String platformName, String minimunRequirements,
            String recommendedRequirements, double originalPrice, double discountedPrice, LocalDate fechaLanzamiento) {
        this.id = id;
        this.gameScore = gameScore;
        this.name = name;
        this.gameDeveloper = gameDeveloper;
        this.gameDistributor = gameDistributor;
        this.pictureGame = pictureGame;
        this.pictureDeveloper = pictureDeveloper;
        this.gameDescription = gameDescription;
        this.platformName = platformName;
        this.minimunRequirements = minimunRequirements;
        this.recommendedRequirements = recommendedRequirements;
        this.originalPrice = originalPrice;
        this.discountedPrice = discountedPrice;
        this.fechaLanzamiento = fechaLanzamiento;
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

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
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
        this.originalPrice = originalPrice;
    }

    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }
}
