package org.sergiolozanoprofe.util;

public class InputParser {
    private InputParser () {
        //utilidad estatica
    }
    public static int parseInt(String s) {
        if (s == null) throw new NumberFormatException("Entrada Nula");
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("No es un entero valido");
        }
    }

    public static org.sergiolozanoprofe.model.OperationType parseOperationType(String s) {
        return org.sergiolozanoprofe.model.OperationType.fromString(s);
    }

}
