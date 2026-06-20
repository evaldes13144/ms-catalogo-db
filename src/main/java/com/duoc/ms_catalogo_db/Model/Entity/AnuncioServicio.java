package com.duoc.ms_catalogo_db.Model.Entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@Entity
@Table(name = "anuncios_servicios")
public class AnuncioServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "chica_id", nullable = false)
    private Long chicaId; // ID del usuario tipo 'CHICA' manejado por tu compañero

    @Column(nullable = false, length = 150)
    private String tituloAnuncio;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifaHora;

    @Column(nullable = false, length = 100)
    private String ubicacionCiudad;

    @Column(nullable = false, length = 30)
    private String estado; // "DISPONIBLE", "PAUSADO"
}