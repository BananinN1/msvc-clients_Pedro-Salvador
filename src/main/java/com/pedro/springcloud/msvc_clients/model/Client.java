package com.pedro.springcloud.msvc_clients.model;

import lombok.Data;

@Data
public class Client {
    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private String usuario;
    private String contrasenia;
}