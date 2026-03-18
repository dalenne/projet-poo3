
package main.Modele ;


public class Case{
    private TypeCase tcase ;

    public Case(TypeCase tcase){
        this.tcase = tcase ;
    }

    public TypeCase getTypeCase(){return this.tcase ;}
    public void setTypeCase(TypeCase typeCase) {
        this.tcase = typeCase ;
    }
}