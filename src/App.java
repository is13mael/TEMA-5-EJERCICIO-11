public class App {
    public static void main(String[] args){
        try{
            int numeros = Integer.parseInt(System.console().readLine("Introduzca un número: "));
            int maximo = numeros + 4;
            System.out.printf("""
                    %6s  |%7s  |%7s
                    -----------------------------

                    """, "n","n2","n3");
                    while (numeros < maximo) {
                        System.out.printf("""
                                %7d | %7.0f | %7.0f
                                """, numeros, Math.pow(numeros, 2), Math.pow(numeros, 3));

                                numeros++;
                    }
                    } catch(NumberFormatException e){
                        System.out.println("Introduzca un número positivo.");
                    } catch(Exception e){
                        System.out.println("Ha ocurrido un error inesperado");
                    }
        }
    }
