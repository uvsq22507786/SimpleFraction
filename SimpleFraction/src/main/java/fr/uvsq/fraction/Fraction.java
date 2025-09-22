package fr.uvsq.fraction;

public class Fraction extends Number  {

    private static final Fraction ZERO = new Fraction(0,1);
    private static final Fraction UN = new Fraction(1,1);

    private int numerateur;
    private int denominateur;

    public Fraction(int numerateur, int denominateur) {
        this.numerateur = numerateur ;

        if (denominateur == 0) {
            throw new IllegalArgumentException("Le dénominateur ne peut pas être zéro.");
            }
        this.denominateur = denominateur ;
    }

    public Fraction(int numerateur) {
        this.numerateur = numerateur ;
        this.denominateur = 1 ;
    }

    public Fraction() {
        this.numerateur = 0 ;
        this.denominateur = 1 ;
    }

    @Override
    public String toString() {
        return numerateur + "/" + denominateur;
    }

    public double doubleValue() {
        return (double)numerateur / (double)denominateur;
    }

    public Fraction add(Fraction toAdd) {
        int resNum = this.numerateur * toAdd.denominateur + toAdd.numerateur * this.denominateur;
        int resDen = this.denominateur * toAdd.denominateur;
        return new Fraction(resNum, resDen);
    }

    public boolean equalsFraction(Fraction toEqual) {
        int left = this.numerateur * toEqual.denominateur;
        int right = this.denominateur * toEqual.numerateur;
        if (left==right) {
            return true;
        }else{
            return false;
        }
    }

    public int compareTo(Fraction toCompare) {
        int left = this.numerateur * toCompare.denominateur;
        int right = this.denominateur * toCompare.numerateur;
        if (left > right) {
            return 1;
        }else{
            if (left == right){
                return 0;
            }else{
                return -1;
            }
        }
    }




    @Override
    public int intValue() {
        return numerateur / denominateur;
    }

    @Override
    public long longValue() {
        return (long) numerateur / denominateur;
    }

    @Override
    public float floatValue() {
        return (float) numerateur / denominateur;
    }





    public int getNumerateur(){
        return numerateur;
    }

    public int getDenominateur(){
        return denominateur;
    }
}
