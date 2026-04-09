package pacientesodontologia.demo.controller;

import org.springframework.web.bind.annotation.*;
import pacientesodontologia.demo.Model.Paciente;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private List<Paciente> listaPacientes = new ArrayList<>();
    private int proximoId = 1;




    @PostMapping
    public String crearPaciente(@RequestBody Paciente paciente) {
        paciente.setId(proximoId++);
        listaPacientes.add(paciente);
        return "Paciente creado con exito" + paciente.getId() + " nombre " + paciente.getNombre();
    }

    @GetMapping
    public List<Paciente> listarPacientes() {
        return listaPacientes;
    }

    @GetMapping("/menores")
    public List<Paciente> listarMenores() {
        List<Paciente> listarMenores = new ArrayList<>();
        LocalDate fechaActual = LocalDate.now();

        for(Paciente paciente : listaPacientes) {
            int edad = Period.between(paciente.getFechaNacimiento(), fechaActual).getYears();

            if(edad < 18) {
                listarMenores.add(paciente);
            }
        }

        return listarMenores;

    }




}
