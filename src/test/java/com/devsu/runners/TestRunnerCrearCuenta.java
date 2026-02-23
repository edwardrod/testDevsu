package com.devsu.runners;

import com.intuit.karate.junit5.Karate;

public class TestRunnerCrearCuenta {
	@Karate.Test
	Karate testCrearCuenta() {
		return Karate.run("classpath:features/gestionUsuario.feature").tags("@Signup");
	}
}
