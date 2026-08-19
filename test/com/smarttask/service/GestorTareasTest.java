package com.smarttask.service;

import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GestorTareasTest {

    private GestorTareas gestor;

    @BeforeEach
    public void setUp() {
        gestor = new GestorTareas();
    }

    @Test
    public void testAgregarTarea() {
        Tarea tarea = new TareaNormal(0, "Revisar stock de repuestos en bodega Emat");
        gestor.agregarTarea(tarea);

        assertEquals(1, tarea.getId());
        assertEquals(1, gestor.getTareas().size());

        Tarea tareaUrgente = new TareaUrgente(0, "Reponer inventario critico linea produccion Emat", 2);
        gestor.agregarTarea(tareaUrgente);

        assertEquals(2, tareaUrgente.getId());
        assertEquals(2, gestor.getTareas().size());
    }

    @Test
    public void testListarTareas() {
        Tarea tarea1 = new TareaNormal(0, "Actualizar planilla de inventario Emat");
        Tarea tarea2 = new TareaUrgente(0, "Auditar bodega central Emat", 1);
        gestor.agregarTarea(tarea1);
        gestor.agregarTarea(tarea2);

        assertDoesNotThrow(() -> gestor.listarTareas());
        assertEquals(2, gestor.getTareas().size());
        assertTrue(tarea1.toString().contains("[NORMAL]"));
        assertTrue(tarea2.toString().contains("[URGENTE]"));
    }

    @Test
    public void testMarcarComoCompletada() {
        Tarea tarea = new TareaNormal(0, "Verificar codigos de barra en sistema Emat");
        gestor.agregarTarea(tarea);

        gestor.marcarComoCompletada(tarea.getId());

        assertTrue(tarea.isCompletado());

        gestor.marcarComoCompletada(999);
    }
}
