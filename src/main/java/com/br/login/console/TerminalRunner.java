package com.br.login.console;

import com.br.login.entity.Usuario;
import com.br.login.service.UsuarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class TerminalRunner implements CommandLineRunner {

  private final UsuarioService service;

  public TerminalRunner(UsuarioService service) {
    this.service = service;
  }

  @Override
  public void run(String... args) throws Exception {
    Scanner scanner = new Scanner(System.in);
    boolean rodando = true;


    System.out.println("SISTEMA DE LOGIN DO IAN DIAS ");

    while (rodando){
      System.out.println("\nESCOLHA UMA OPÇÃO:");
      System.out.println("1 - Cadastrar novo usuário");
      System.out.println("2 - Fazer Login");
      System.out.println("3 - Sair");
      System.out.print("Sua escolha: ");

      int opcao = scanner.nextInt();
      scanner.nextLine();

      switch (opcao) {
        case 1:
          cadastrar(scanner);
          break;
        case 2:
          logar(scanner);
          break;
        case 3:
          System.out.println("Encerrando... Até!");
          rodando = false;
          break;
        default:
          System.out.println("Opção inválida!");
      }
    }
  }

  private void cadastrar(Scanner scanner) {
    System.out.print("\n--- CADASTRO ---\nDigite o username: ");
    String username = scanner.nextLine();

    System.out.println("Digite a senha: ");
    String senha = scanner.nextLine();

    Usuario newUsuario = new Usuario(username, senha);

    try{
      service.cadastrarUsuario(newUsuario);
      System.out.println("Cadastrado com sucesso!");
    } catch (Exception e){
      System.out.println("Erro ao cadastar: " + e.getMessage());
    }
  }


  private void logar(Scanner scanner) {
    System.out.print("\n--- LOGIN ---\nDigite o username: ");
    String username = scanner.nextLine();

    System.out.println("Digite a senha: ");
    String senha = scanner.nextLine();

    if (service.Login(username, senha)){
      System.out.println("Logado com sucesso! Bem vindo, " + username);
    } else {
      System.out.println("Login falhou. Usuario ou senha incorretos!");
    }
  }
}
