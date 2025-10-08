public class App {
    public static void main(String[] args) throws Exception {
        
        //Declaración
        int[][] arrBia;
        //Inicialización
        arrBia=new int[4][4]; //4 filas y 4 columnas
        int[][] arrBib= new int[4][4]; //declaracion e inicializacion

        //Declaracion Literal
        int[][] arrBic={
            {1,2,3,4},
            {1,2,3,4},
            {1,2,3,4},
            {1,2,3,4}
        };

        //acceso
        System.out.println(arrBia[1][1]); //va a dar 0
        System.out.println(arrBia[0][3]); // es 4

        //Modificacion
        arrBic[0][0]=4; //eol 1 se cambia a 4 de la primera fila

        //recorridp(usando for each)
        for(int[] fila : arrBic){
            for (int valor : fila) {
                System.out.print(valor);

            }
            System.out.println();
        }

        // el .legth te va a dar el numero de filas
        System.out.println(arrBic.length);

        //arreglo irregular o jagged
        int[][] arrBiJagged = {
            {1,2},
            {1,2,3,4},
            {1,2,3},
            {1,2,3}

        };

        //recorrido usando un for normal
        for(int i=0; i < arrBiJagged.length; i++){
            for (int j = 0; j < arrBiJagged[i].length; j++) {
                System.out.print(arrBic[i][j]);
            }
        }
        
        
}
}
