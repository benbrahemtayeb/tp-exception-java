/* class Factorielle{ 
    public static void main (String[] args){
        int i, nbEntiers=0, factorielle=1;
        int ancien;
        try{
            nbEntiers= Integer.parseInt(args[0]);
            if(nbEntiers<0){
                throw new EntierNegativeExcetpion();
            }
            if(nbEntiers>20){
                throw new EntierSupException();
            }
            for (i=2;i<= nbEntiers;i++){
                ancien=factorielle;
                factorielle *= i;
            }
        System.out.println(" Voila la factorielle des "+ nbEntiers +" premiers entiers : "+ factorielle );
        }catch(NumberFormatException e){
            System.out.println("La base de la factorielle doit etre un entier");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Donnez un paramètre a la base de la factorielle");
        }catch(EntierNegativeExcetpion a){
            System.out.println("Erreur: "+a.getMessage());
        }catch(EntierSupException e){
            System.out.println("Erreur: "+e.getMessage());
        }
    
}} */
class Factorielle{ 
    public static void main (String[] args){
        int i, nbEntiers = 0, factorielle = 1;
        int ancien;
        try {
            nbEntiers = Integer.parseInt(args[0]);     
            if(nbEntiers >= 20){
                throw new EntierSupException();
            }
            if(nbEntiers<0){
                throw new EntierNegativeExcetpion();
            }
            for (i = 2; i <= nbEntiers; i++){
                ancien = factorielle;
                factorielle *= i;
            }
            System.out.println(" Voila la factorielle des " + nbEntiers + " premiers entiers : " + factorielle);
                    
        }catch(NumberFormatException | EntierNegativeExcetpion e) {
            System.out.println("Erreur : "+e.getMessage());
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Donnez un paramètre a la base de la factorielle");
        }catch(EntierSupException e){
            System.out.println("Erreur: "+e.getMessage());
        }
    }
}