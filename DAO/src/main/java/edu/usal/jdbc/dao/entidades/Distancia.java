package edu.usal.jdbc.dao.entidades;

import javax.persistence.*;

@Entity
@Table(name = "distancias")
public class Distancia {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        // Relación unidireccional para simplificar
        @OneToOne
        @JoinColumn(name = "id_ciudad_origen")
        private Ciudad origen;

        @OneToOne
        @JoinColumn(name = "id_ciudad_destino")
        private Ciudad destino;

        @Column(name = "kilometros")
        private Double kilometros;

        public Distancia() {}
        public Distancia(Ciudad origen, Ciudad destino, Double kilometros) {
            this.origen = origen;
            this.destino = destino;
            this.kilometros = kilometros;
        }

        // Getters y Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Ciudad getOrigen() { return origen; }
        public void setOrigen(Ciudad origen) { this.origen = origen; }
        public Ciudad getDestino() { return destino; }
        public void setDestino(Ciudad destino) { this.destino = destino; }
        public Double getKilometros() { return kilometros; }
        public void setKilometros(Double kilometros) { this.kilometros = kilometros; }

}
