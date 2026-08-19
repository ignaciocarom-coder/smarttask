package com.smarttask.service;

import com.smarttask.model.Tarea;
import java.util.ArrayList;
import java.util.List;

public class GestorTareas implements Accionable {
    private List<Tarea> tareas;
    private int siguienteId;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.siguienteId = 1;
    }

    @Override
    public void agregarTarea(Tarea tarea) {
        tarea.setId(siguienteId);
        siguienteId++;
        tareas.add(tarea);
    }

    @Override
    public void listarTareas() {
        System.out.println("TAREAS ACTIVAS");
        for (int i = 0; i < tareas.size(); i++) {
            Tarea t = tareas.get(i);
            if (!t.isCompletado()) {
                System.out.println(t.toString());
            }
        }

        System.out.println("TAREAS COMPLETADAS");
        for (int i = 0; i < tareas.size(); i++) {
            Tarea t = tareas.get(i);
            if (t.isCompletado()) {
                System.out.println(t.toString());
            }
        }
    }

    @Override
    public void eliminarTarea(int id) {
        Tarea encontrada = buscarPorId(id);
        if (encontrada == null) {
            System.out.println("Tarea no encontrada.");
        } else {
            tareas.remove(encontrada);
        }
    }

    @Override
    public void marcarComoCompletada(int id) {
        Tarea encontrada = buscarPorId(id);
        if (encontrada == null) {
            System.out.println("Tarea no encontrada.");
        } else {
            encontrada.setCompletado(true);
        }
    }

    public Tarea buscarPorId(int id) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).getId() == id) {
                return tareas.get(i);
            }
        }
        return null;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}
