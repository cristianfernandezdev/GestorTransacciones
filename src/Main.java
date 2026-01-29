import java.io.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {
        Map<String, BigDecimal> cuentas = new HashMap<>();
        List<Transaccion> transacciones = new ArrayList<>();
        List<String> errores = new ArrayList<>();
        String ruta = System.getProperty("user.dir");
        ruta += File.separator + "transacciones" + File.separator + "transacciones.txt";
        try ( BufferedReader leer = new BufferedReader(new FileReader(ruta));) {
            String linea;
            while ((linea = leer.readLine()) != null) {
                try {


                if (linea.split("#").length != 5) {
                    String error ="La linea no tiene el formato correcto: " + linea;
                    errores.add(error);
                    continue;
                }else{
                    String[] partes = linea.split("#");
                    long milis = Long.parseLong(partes[1]);
                    Instant instant = Instant.ofEpochMilli(milis);
                    LocalDateTime fecha = LocalDateTime.ofInstant(instant, java.time.ZoneId.systemDefault());
                    System.out.println(linea);
                    String cuentas1[] = partes[2].split("=>");
                    if(cuentas1.length != 2){
                        System.out.println("La linea no tiene el formato correcto en las cuentas: " + linea);
                        continue;
                    }
                    String cuentaOrigen = cuentas1[0];
                    String cuentaDestino = cuentas1[1];
                    BigDecimal monto = new BigDecimal(partes[3]);
                    if (monto.compareTo(BigDecimal.ZERO) <= 0) {
                        System.out.println("Error de negocio: Monto no válido (negativo o cero): " + linea);
                        continue;
                    }

                    String firma = partes[4];
                    Transaccion transaccion = new Transaccion(partes[0], fecha, cuentaOrigen, cuentaDestino, monto, firma);
                    transacciones.add(transaccion);
                }
                }      catch (NumberFormatException e) {
                    System.out.println("Error al convertir un numero: " + e.getMessage());
                    String error ="Error al convertir un numero en la linea: " + linea;
                    errores.add(error);
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(("Transacciones validadas : " ) + transacciones.size());

            for (Transaccion t : transacciones) {

                String origen = t.getOrigen();
                String destino = t.getDestino();
                BigDecimal monto = t.getMonto();

                BigDecimal saldoOrigen = cuentas.getOrDefault(origen, BigDecimal.ZERO);


                BigDecimal nuevoSaldoOrigen = saldoOrigen.subtract(monto);

                cuentas.put(origen, nuevoSaldoOrigen);

                BigDecimal saldoDestino = cuentas.getOrDefault(destino, BigDecimal.ZERO);

                BigDecimal nuevoSaldoDestino = saldoDestino.add(monto);


                cuentas.put(destino, nuevoSaldoDestino);
            }
            for (Map.Entry<String, BigDecimal> cuenta : cuentas.entrySet()) {
            System.out.println("Cuenta: " + cuenta.getKey() + " - Saldo: " + cuenta.getValue());
            }

        try (BufferedWriter reporteErrores = new BufferedWriter(new FileWriter("errores.log"));){

            for (String error : errores) {
                reporteErrores.write(error);
                reporteErrores.newLine();
            }
        } catch (IOException e) {
            System.out.println("No se a podido escribir el log de errores");
        }

        }



    }
