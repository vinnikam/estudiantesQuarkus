package edu.ucentral.vinni.equipos.aplicacion;

import edu.ucentral.vinni.equipos.dominio.Equipo;
import edu.ucentral.vinni.equipos.dominio.RepositorioEquipo;
import edu.ucentral.vinni.equipos.infraestructura.EquipoDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped

public class ServicioEquipo {
    @Inject
    private RepositorioEquipo repositorioEquipo;
    @Transactional
    public void crear(EquipoDto equipoDto) {
        Equipo equipo = Equipo.builder()
                .nombre(equipoDto.nombre())
                .direccion(equipoDto.direccion())
                .build();
        this.repositorioEquipo.persist(equipo);
    }
    public List<Equipo> consultarTodos() {
        return this.repositorioEquipo.listAll();
    }

}
