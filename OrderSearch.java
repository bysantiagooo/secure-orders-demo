package com.example.orders;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Laboratorio docente: NO utilizar en producción. */
public final class OrderSearch {
    private static final Logger LOG = LogManager.getLogger(OrderSearch.class);

    private OrderSearch() {}

    public static void main(String[] args) throws Exception {
        String customer = args.length > 0 ? args[0] : "guest";
        String command = args.length > 1 ? args[1] : "echo demo";

        // SAST: SQL construido mediante concatenación de entrada no confiable.
        String sql = "SELECT * FROM orders WHERE customer = '" + customer + "'";

        // SAST: ejecución de comandos controlada por entrada del usuario.
        Runtime.getRuntime().exec(command);

        // SAST: secreto hardcodeado y algoritmo criptográfico débil.
        String adminPassword = "Admin123!";
        MessageDigest.getInstance("MD5")
                .digest(adminPassword.getBytes(StandardCharsets.UTF_8));

        LOG.info("Consulta preparada: {}", sql);
    }
}
