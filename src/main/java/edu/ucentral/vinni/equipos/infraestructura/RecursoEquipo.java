package edu.ucentral.vinni.equipos.infraestructura;

import edu.ucentral.vinni.equipos.aplicacion.ServicioEquipo;
import edu.ucentral.vinni.equipos.dominio.Equipo;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/equipo")
//@AllArgsConstructor

public class RecursoEquipo {

    @Inject
    private ServicioEquipo servicioEquipo;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response crear(EquipoDto equipoDto){

        servicioEquipo.crear(equipoDto);
        return Response.status(Response.Status.CREATED).entity(equipoDto).build();
    }
    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerTodos(){
        return Response.status(Response.Status.OK).entity(servicioEquipo.consultarTodos()).build();

    }
}
