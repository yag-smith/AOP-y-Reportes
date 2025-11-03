package com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "auditoria")
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private String tabla;

    @Column(name = "id_registro")
    private Integer idRegistro;

    private Date fecha;
    private String usuario;
    private String tipo;

    public Auditoria() {
    }
    public Auditoria(String tabla, Integer idRegistro, Date fecha, String usuario, String tipo) {
        this.tabla = tabla;
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.usuario = usuario;
        this.tipo = tipo;
    }

    public void setEntidadId(Long id) {
        this.idRegistro = (id != null) ? id.intValue() : null;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getId() {
        return id;
    }


    public Integer getIdRegistro() {
        return idRegistro;
    }


    public String getUsuario() {
        return usuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "Auditoria{" +
                "id=" + id +
                ", tabla='" + tabla + '\'' +
                ", idRegistro=" + idRegistro +
                ", tipo='" + tipo + '\'' +
                ", usuario='" + usuario + '\'' +
                ", fecha=" + fecha +
                '}';
    }
}
