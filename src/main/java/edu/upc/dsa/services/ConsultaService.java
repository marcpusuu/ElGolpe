package edu.upc.dsa.services;

import edu.upc.dsa.dto.ConsultaTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

// Minimo 2: ruta dummy, solo muestra la consulta por consola
@Api(value = "/elgolpe/question", description = "Consultas")
@Path("/elgolpe/question")
public class ConsultaService {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @ApiOperation(value = "Enviar una consulta")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Consulta recibida")
    })
    public Response enviarConsulta(ConsultaTO consulta) {
        System.out.println("Nueva consulta:");
        System.out.println("date: " + consulta.getDate());
        System.out.println("title: " + consulta.getTitle());
        System.out.println("message: " + consulta.getMessage());
        System.out.println("sender: " + consulta.getSender());

        return Response.status(201).build();
    }
}
