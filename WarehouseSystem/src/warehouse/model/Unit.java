package warehouse.model;

public enum Unit{
    PIECE("штука"),
    BOX("коробка"),
    KILOGRAM("килограмм"),
    LITER("литр"),
    METER("метр");

    private String descrption;

    Unit(String descrption){
        this.descrption = descrption;
    }

    public String getDescription(){
        return descrption;
    }

}





