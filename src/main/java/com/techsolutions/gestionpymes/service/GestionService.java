package com.techsolutions.gestionpymes.service;

import com.techsolutions.gestionpymes.clientes.Cliente;
import com.techsolutions.gestionpymes.inventario.Producto;
import com.techsolutions.gestionpymes.pagos.PasarelaPago;
import com.techsolutions.gestionpymes.pagos.PayPalAdapter;
import com.techsolutions.gestionpymes.pagos.PlinAdapter;
import com.techsolutions.gestionpymes.pagos.YapeAdapter;
import com.techsolutions.gestionpymes.pedidos.HistorialPedidos;
import com.techsolutions.gestionpymes.pedidos.Pedido;
import com.techsolutions.gestionpymes.pedidos.ProcesarPedidoComando;
import com.techsolutions.gestionpymes.precios.CalculadoraPrecios;
import com.techsolutions.gestionpymes.precios.PrecioDescuento;
import com.techsolutions.gestionpymes.precios.PrecioEstandar;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GestionService {

    private List<Producto> baseDatosInventario = new ArrayList<>();
    private List<Cliente> baseDatosClientes = new ArrayList<>();
    private List<String> historialVentas = new ArrayList<>();
    private HistorialPedidos historial = new HistorialPedidos();
    private Pedido pedidoActual = new Pedido();
    private double totalIngresos = 0; // NUEVO: Para el reporte

    public GestionService() {
        baseDatosInventario.add(new Producto("P001 - Laptop HP", 15, 5, 1200.0));
        baseDatosInventario.add(new Producto("P002 - Mouse Logitech", 3, 5, 35.0));
        baseDatosInventario.add(new Producto("P003 - Teclado Mecánico", 20, 5, 150.0));

        for (Producto p : baseDatosInventario) {
            p.agregarObservador((prod, s, m) -> System.out.println("ALERTA: " + prod));
        }

        baseDatosClientes.add(new Cliente("12345678", "Juan Perez"));
        baseDatosClientes.add(new Cliente("87654321", "Maria Lopez"));
    }

    // --- PRODUCTOS ---
    public List<Producto> buscarProductos(String filtro) {
        List<Producto> resultados = new ArrayList<>();
        for (Producto p : baseDatosInventario) {
            if (p.getNombre().toLowerCase().contains(filtro.toLowerCase())) resultados.add(p);
        }
        return resultados;
    }

    public String agregarProducto(String nombre, int stock, int minimo, double precio) {
        baseDatosInventario.add(new Producto(nombre, stock, minimo, precio));
        return "✅ Producto agregado.";
    }

    public String editarProducto(String original, String nombre, int stock, int minimo, double precio) {
        for (Producto p : baseDatosInventario) {
            if (p.getNombre().equalsIgnoreCase(original)) {
                p.setNombre(nombre); p.setStockMinimo(minimo); p.setPrecio(precio); p.setStock(stock);
                return "✅ Producto editado.";
            }
        }
        return "❌ No encontrado.";
    }

    public String eliminarProducto(String nombre) {
        baseDatosInventario.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
        return "🗑️ Eliminado.";
    }

    // --- CLIENTES ---
    public List<Cliente> getClientes() { return baseDatosClientes; }

    public String agregarCliente(String doc, String nombre) {
        baseDatosClientes.add(new Cliente(doc, nombre));
        return "✅ Cliente agregado.";
    }

    // --- PAGOS Y PEDIDOS ---
    public String procesarPago(String clienteDoc, String nombreProducto, int cantidad, String metodoPago, String estrategia) {
        Cliente cliente = baseDatosClientes.stream().filter(c -> c.getDocumento().equals(clienteDoc)).findFirst().orElse(null);
        if (cliente == null) return "❌ Cliente no encontrado.";

        for (Producto p : baseDatosInventario) {
            if (p.getNombre().equalsIgnoreCase(nombreProducto)) {
                if (p.getStock() >= cantidad) {

                    CalculadoraPrecios calc = new CalculadoraPrecios();
                    if ("VIP".equalsIgnoreCase(estrategia)) calc.setEstrategia(new PrecioDescuento(0.15));
                    else if ("TEMPORADA".equalsIgnoreCase(estrategia)) calc.setEstrategia(new PrecioDescuento(0.10));
                    else calc.setEstrategia(new PrecioEstandar());

                    double montoTotal = calc.obtenerPrecioFinal(p.getPrecio() * cantidad);

                    PasarelaPago pasarela;
                    if ("YAPE".equalsIgnoreCase(metodoPago)) pasarela = new YapeAdapter();
                    else if ("PLIN".equalsIgnoreCase(metodoPago)) pasarela = new PlinAdapter();
                    else pasarela = new PayPalAdapter();

                    if (!pasarela.pagar(montoTotal)) return "❌ Pago rechazado por " + metodoPago + ".";

                    ProcesarPedidoComando cmd = new ProcesarPedidoComando(pedidoActual, montoTotal);
                    historial.ejecutarComando(cmd);
                    p.setStock(p.getStock() - cantidad);

                    totalIngresos += montoTotal; // Guardamos para el reporte

                    historialVentas.add("Cliente: " + cliente.getNombre() + " | " + cantidad + " " + nombreProducto + " | S/" + montoTotal + " | " + metodoPago + " | Estrategia: " + estrategia);
                    return "✅ Venta exitosa a " + cliente.getNombre() + " vía " + metodoPago + " por S/" + montoTotal + ".";
                }
                return "❌ Stock insuficiente.";
            }
        }
        return "❌ Producto no encontrado.";
    }

    public String deshacerVenta() {
        if (!historialVentas.isEmpty()) {
            historialVentas.remove(historialVentas.size() - 1);
            totalIngresos = Math.max(0, totalIngresos - pedidoActual.total); // Restamos del reporte
        }
        historial.deshacerUltimoComando();
        return "⏪ Operación deshecha.";
    }

    // --- INVENTARIO Y REPORTES ---
    public List<Producto> verInventario() { return baseDatosInventario; }
    public List<String> verHistorialVentas() { return historialVentas; }

    public int getTotalProductos() { return baseDatosInventario.size(); }
    public int getStockBajo() { return (int) baseDatosInventario.stream().filter(p -> p.getStock() < p.getStockMinimo()).count(); }

    // NUEVO: Genera el documento financiero dinámico para el Proxy
    public String generarResumenFinanciero() {
        double valorInventario = baseDatosInventario.stream().mapToDouble(p -> p.getPrecio() * p.getStock()).sum();

        return "📊 REPORTE FINANCIERO (TechSolutions S.A.)<br>" +
                "========================================<br>" +
                "• Total de Ventas Realizadas: " + historialVentas.size() + "<br>" +
                "• Ingresos Totales (Caja): S/ " + String.format("%.2f", totalIngresos) + "<br>" +
                "• Valor del Inventario Actual: S/ " + String.format("%.2f", valorInventario) + "<br>" +
                "• Productos en Stock Crítico: " + getStockBajo() + "<br>" +
                "========================================<br>" +
                "Estado: Operaciones Saludables.";
    }
}