package com.devsu.runners;

import com.intuit.karate.junit5.Karate;

public class TestRunnerInicioSesion {
    @Karate.Test
    Karate testIniciarSesion() {
        return Karate.run("classpath:features/gestionUsuario.feature").tags("@Login");
    }
}
