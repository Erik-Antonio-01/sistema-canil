package view;

import java.sql.SQLException;
import java.util.List;

import db.CachorroDAO;
import db.RacaDAO;
import model.Cachorro;
import model.Raca;

public class Main {

	public static void main(String[] args) {
		 try {
			 	
	            Cachorro cachorro1 = new Cachorro(1, "Bruce");
	            Cachorro cachorro2 = new Cachorro(2, "Pitoco");

	            Raca raca1 = new Raca(1, "Pitbull", "Bruto e grande");
	            Raca raca2 = new Raca(2, "Salsicha", "Preguiçoso e largo");

	            
	            CachorroDAO cachorroDAO = new CachorroDAO();
	            RacaDAO racaDAO = new RacaDAO();

	            
	            cachorroDAO.salvar(cachorro1);
	            cachorroDAO.salvar(cachorro2);

	            racaDAO.salvar(raca1);
	            racaDAO.salvar(raca2);

	            
	            System.out.println(" Lista de Cachorros:");
	            List<Cachorro> cachorros = cachorroDAO.findAll();
	            for (Cachorro c : cachorros) {
	                System.out.println("ID: " + c.getId() + " - Nome: " + c.getNome());
	            }

	            
	            System.out.println("\n Lista de Raças:");
	            List<Raca> racas = racaDAO.findAll();
	            for (Raca r : racas) {
	                System.out.println("ID: " + r.getId() + " - Nome: " + r.getNome() + " - Características: " + r.getCaracteristicas());
	            }

	            
	            System.out.println("\n Buscando cachorro com nome 'Pitoco':");
	            List<Cachorro> resultadoBusca = cachorroDAO.findByName("Pitoco");
	            for (Cachorro c : resultadoBusca) {
	                System.out.println("Encontrado: " + c.getNome());
	            }

	            
	            System.out.println("\n Buscando raça com nome 'Bruce':");
	            List<Raca> resultadoRaca = racaDAO.findByName("Bruce");
	            for (Raca r : resultadoRaca) {
	                System.out.println("Encontrada: " + r.getNome() + " - Características: " + r.getCaracteristicas());
	            }

	        } catch (SQLException e) {
	            System.err.println("Erro no banco de dados: " + e.getMessage());
	        }

	}

}
