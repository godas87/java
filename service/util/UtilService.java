package com.example.app.service.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.app.dao.UtilDAO;

import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class UtilService {

    @Autowired
    private UtilDAO utilDAO;

    public Date getDtVencimento(String data) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        Date ultimoDiaUtil = sdf.parse(data);
        calendar.setTime(ultimoDiaUtil);
        ultimoDiaUtil = getUltimoDiaUtilDoMes(calendar).getTime();
        try {
            ultimoDiaUtil = this.utilDAO.buscarDataVencimento(ultimoDiaUtil);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ultimoDiaUtil;
    }

    private static Calendar getUltimoDiaUtilDoMes(Calendar calendar) {
        //ajusta para o último dia do mês
        calendar.add(Calendar.MONTH, 1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.add(Calendar.DATE, -1);
        while(calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY ||
                calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
            calendar.add(Calendar.DATE, -1);
        }
        return calendar;
    }


    public Set<String> generateRandomStringNumbers(int minNumber,int maxNumber,  int totalNumbersToGenerate,List<Integer> prohibitedNumbers) {
        if(!(maxNumber - minNumber - numbersInRange(minNumber,maxNumber,prohibitedNumbers) >= totalNumbersToGenerate)){
            throw new IllegalStateException("Erro ao tentar gerar número aleatório.");
        }
        Set<String> numerosAleatorios = new HashSet<>();
        String formatacaoNumero = String.valueOf(maxNumber).replaceAll("[0-9]", "0");
        for(int i = 0; i < totalNumbersToGenerate; ) {
            int numeroAleatorio = (int)(Math.random() * (maxNumber - minNumber + 1)) + minNumber;
            if (!prohibitedNumbers.contains(numeroAleatorio)) {
                String numero = String.valueOf(numeroAleatorio);
                numerosAleatorios.add((formatacaoNumero + numero).substring(numero.length()));
                i ++;
            }
        }
        return numerosAleatorios;
    }


    private int numbersInRange(int mimNumber, int maxNumber, List<Integer> numbers){
        int totalNumeros = 0;
        for (int number: numbers)
            if(number >= mimNumber && number <= maxNumber){
               totalNumeros++;
            }
        return totalNumeros;
    }

    public static boolean isNumber(Integer number) {
        return number != null && number > 0;
    }

    public static void validarNumTelefone(String telefone) throws Exception {
        if (telefone == null) {
            throw new Exception();
        }
        BigInteger tel = new BigInteger(telefone);
        if (telefone.isEmpty() || tel.toString().length() > 13 || tel.toString().length() < 11) {
            throw  new Exception();
        }
    }

    public static boolean validaNumeroTelefone(String numero) {
        String NUMERO_TELEFONE = "^(\\+\\d{1,3}[- ]?)?\\d{10,11}$";
        Pattern NUMERO_TELEFONE_PATTERN = Pattern.compile(NUMERO_TELEFONE);

        if (numero == null) {
            return false;
        }

        Matcher matcher = NUMERO_TELEFONE_PATTERN.matcher(numero);
        return matcher.matches();
    }


}
