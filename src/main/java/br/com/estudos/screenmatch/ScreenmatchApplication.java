package br.com.estudos.screenmatch;

import br.com.estudos.screenmatch.model.DadoSerie;
import br.com.estudos.screenmatch.service.ConsumirApi;
import br.com.estudos.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {

        SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumirApi = new ConsumirApi();
        var json = consumirApi.obterDados("https://omdbapi.com/?t=teen+wolf&Sesion=1&apiKey=edc831ac");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadoSerie dados = conversor.obterDados(json, DadoSerie.class);
        System.out.println(dados);
    }
}
