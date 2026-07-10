public class Main {
    public static void main(String[] args) {

        /** programa 2
         * Cuenta regresiva de 15 segundos
         *
         * Luis Enrique Leyva Flores
         * **/

        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                try{
                    for(int i =15; i>= 0; i--){
                        System.out.println( i);
                        Thread.sleep(1000);
                    }

                    System.out.println("Fin del programa....");
                    System.exit(0);
                }catch (Exception e ){
                    System.out.println("Ocurrio un problema con la ejecucion :C" + e );
                }
            }
        });

        System.out.println("Inicia cuanta regresiva...");
        hilo.start();
    }

}