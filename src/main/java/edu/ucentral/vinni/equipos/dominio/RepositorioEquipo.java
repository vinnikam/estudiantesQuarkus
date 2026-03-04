package edu.ucentral.vinni.equipos.dominio;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RepositorioEquipo implements PanacheRepository<Equipo> {
}
