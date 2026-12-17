package edu.upc.dsa.elgolpe.models;

public class Consulta {
    private String date;
    private String title;
    private String message;
    private String sender;

    public Consulta(String date, String title, String message, String sender) {
        this.date = date;
        this.title = title;
        this.message = message;
        this.sender = sender;
    }
}
