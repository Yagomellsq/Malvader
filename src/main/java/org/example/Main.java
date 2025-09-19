package org.example;

import org.example.bancoController.FuncionarioCSV;
import org.example.bancoController.RelatorioCSV;
import org.example.bancoController.HibernateToCSV;
import org.example.controller.*;
import org.example.dao.UsuarioDAO;
import org.example.entity.*;
import org.example.view.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

public class Main {
    public static String nome = "A";
    public static void main(String[] args) throws IOException {

        var view = new Frame();


        UsuarioDAO usuarioDAO = new UsuarioDAO();

        FuncionarioController funcionarioController = new FuncionarioController();
        ClienteController clienteController = new ClienteController();
        UsuarioController usuarioController = new UsuarioController();
        EnderecoController enderecoController = new EnderecoController();
        ContaController contaController = new ContaController();
        ContaCorrenteController contaCorrenteController = new ContaCorrenteController();
        ContaPoupancaController contaPoupancaController = new ContaPoupancaController();
        RelatorioController relatorioController = new RelatorioController();
        TransacaoController transacaoController = new TransacaoController();




        HibernateToCSV hibernateToCSV = new HibernateToCSV();
        hibernateToCSV.exportarParaCSV();
        FuncionarioCSV funcionarioCSV = new FuncionarioCSV();
        funcionarioCSV.funcionarioCSV();


        //Fechar a conexão com o banco

        ControllerGeral controllerGeral = new ControllerGeral();



        funcionarioController.fecharOperacao();
        clienteController.fecharOperacao();
        usuarioController.fecharOperacao();
        enderecoController.fecharOperacao();
        contaController.fecharOperacao();
        contaCorrenteController.fecharOperacao();
        contaPoupancaController.fecharOperacao();
        relatorioController.fecharOperacao();
        transacaoController.fecharOperacao();
    }
}
