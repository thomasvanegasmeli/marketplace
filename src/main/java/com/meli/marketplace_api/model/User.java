package com.meli.marketplace_api.model;

public abstract class User {
    
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;

    public User(Long id, String name, String email, String phoneNumber) {

        if (id == null) throw new IllegalArgumentException("El ID del cliente no puede ser nulo");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("El nombre del cliente no puede ser nulo o vacio");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("El correo electronico no puede ser nulo o vacio");
        if (!email.contains("@")) throw new IllegalArgumentException("El correo electronico no cumple con el estandar - debe contener un '@'");
        if (phoneNumber == null || phoneNumber.isBlank()) throw new IllegalArgumentException("El numero de telefono no puede ser nulo o vacio");

        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return String.format("User: { id=%d, name='%s', email='%s', phoneNumber='%s' }", id, name, email, phoneNumber);
    }

}
