package edu.usal.jdbc.dao.entidades;
import javax.persistence.*;
@Entity
@Table(name = "ciudades")

public class Ciudad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

        @Column(name = "nombre", nullable = false)
        private String nombre;

        @ManyToOne
        @JoinColumn(name = "id_provincia", nullable = false)
        private Provincia provincia;

        public Ciudad() {}
        public Ciudad(String nombre, Provincia provincia) {
            this.nombre = nombre;
            this.provincia = provincia;
        }

        // Getters y Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public Provincia getProvincia() { return provincia; }
        public void setProvincia(Provincia provincia) { this.provincia = provincia; }
}

