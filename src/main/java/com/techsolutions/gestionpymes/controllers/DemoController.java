package com.techsolutions.gestionpymes.controllers;

import com.techsolutions.gestionpymes.clientes.Cliente;
import com.techsolutions.gestionpymes.inventario.Producto;
import com.techsolutions.gestionpymes.service.GestionService;
import com.techsolutions.gestionpymes.reportes.ReporteProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class DemoController {

    @Autowired
    private GestionService gestionService;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalProductos", gestionService.getTotalProductos());
        stats.put("stockBajo", gestionService.getStockBajo());
        stats.put("ventasHoy", gestionService.verHistorialVentas().size());
        return stats;
    }

    // VERIFICA QUE ESTO EXISTA
    @GetMapping("/inventario")
    public List<Producto> verInventario() {
        return gestionService.verInventario();
    }

    @GetMapping("/catalogo")
    public List<Producto> buscarProductos(@RequestParam(defaultValue = "") String filtro) { return gestionService.buscarProductos(filtro); }

    @PostMapping("/productos/agregar")
    public String agregar(@RequestParam String nombre, @RequestParam int stock, @RequestParam int minimo, @RequestParam double precio) { return gestionService.agregarProducto(nombre, stock, minimo, precio); }

    @PostMapping("/productos/editar")
    public String editar(@RequestParam String original, @RequestParam String nombre, @RequestParam int stock, @RequestParam int minimo, @RequestParam double precio) { return gestionService.editarProducto(original, nombre, stock, minimo, precio); }

    @PostMapping("/productos/eliminar")
    public String eliminar(@RequestParam String nombre) { return gestionService.eliminarProducto(nombre); }

    @GetMapping("/clientes")
    public List<Cliente> getClientes() { return gestionService.getClientes(); }

    @PostMapping("/clientes/agregar")
    public String agregarCliente(@RequestParam String doc, @RequestParam String nombre) { return gestionService.agregarCliente(doc, nombre); }

    @PostMapping("/pagos/procesar")
    public String procesarPago(@RequestParam String clienteDoc, @RequestParam String producto, @RequestParam int cantidad, @RequestParam String pago, @RequestParam String estrategia) {
        return gestionService.procesarPago(clienteDoc, producto, cantidad, pago, estrategia);
    }

    @PostMapping("/pedidos/deshacer")
    public String deshacer() { return gestionService.deshacerVenta(); }

    @GetMapping("/admin/ventas")
    public List<String> verHistorialVentas() { return gestionService.verHistorialVentas(); }

    @GetMapping("/reportes")
    public String verReporte(@RequestParam String rol) {
        ReporteProxy proxy = new ReporteProxy(rol, gestionService.generarResumenFinanciero());
        try { return proxy.generarReporte(); }
        catch (SecurityException e) { return "ACCESO DENEGADO: El rol '" + rol + "' no tiene permisos."; }
    }
}