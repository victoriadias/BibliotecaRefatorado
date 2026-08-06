package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CalculoAluguelService {

    public static final int PRAZO_PADRAO_DIAS = 7;
    public static final double VALOR_MULTA_POR_DIA = 1.50;
    public static final int QUANTIDADE_MINIMA_DESCONTO = 3;
    public static final double PERCENTUAL_DESCONTO = 0.10;

    public double calcularValorTotal(int quantidade, double valorUnitario) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }

        if (valorUnitario < 0) {
            throw new IllegalArgumentException("Valor unitario nao pode ser negativo.");
        }

        return arredondar(quantidade * valorUnitario);
    }

    public double calcularDesconto(int quantidade, double valorTotal) {
        if (valorTotal < 0) {
            throw new IllegalArgumentException("Valor total nao pode ser negativo.");
        }

        if (quantidade < QUANTIDADE_MINIMA_DESCONTO) {
            return 0.0;
        }

        return arredondar(valorTotal * PERCENTUAL_DESCONTO);
    }

    public double calcularValorComDesconto(int quantidade, double valorUnitario) {
        double total = calcularValorTotal(quantidade, valorUnitario);
        double desconto = calcularDesconto(quantidade, total);

        return arredondar(total - desconto);
    }

    public LocalDate calcularDataPrevistaDevolucao(LocalDate dataRetirada) {
        return calcularDataPrevistaDevolucao(dataRetirada, PRAZO_PADRAO_DIAS);
    }

    public LocalDate calcularDataPrevistaDevolucao(LocalDate dataRetirada, int prazoDias) {
        if (dataRetirada == null) {
            throw new IllegalArgumentException("Data de retirada obrigatoria.");
        }

        if (prazoDias <= 0) {
            throw new IllegalArgumentException("Prazo deve ser maior que zero.");
        }

        return dataRetirada.plusDays(prazoDias);
    }

    public int calcularDiasAtraso(LocalDate dataPrevista, LocalDate dataDevolucao) {
        if (dataPrevista == null || dataDevolucao == null) {
            throw new IllegalArgumentException("Datas obrigatorias.");
        }

        if (!dataDevolucao.isAfter(dataPrevista)) {
            return 0;
        }

        return (int) ChronoUnit.DAYS.between(dataPrevista, dataDevolucao);
    }

    public double calcularMulta(int diasAtraso, int quantidade) {
        if (diasAtraso < 0) {
            throw new IllegalArgumentException("Dias de atraso nao pode ser negativo.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }

        return arredondar(diasAtraso * quantidade * VALOR_MULTA_POR_DIA);
    }

    public double calcularValorFinal(double valorAluguel, double multa) {
        if (valorAluguel < 0 || multa < 0) {
            throw new IllegalArgumentException("Valores nao podem ser negativos.");
        }

        return arredondar(valorAluguel + multa);
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
