/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sandra
 */
public class modelo {
   private double VlrPrestamo;
   private String Tipocuenta;
   private String TipoPrestamo;
   private String DuracionMeses;

    public double getVlrPrestamo() {
        return VlrPrestamo;
    }

    public void setVlrPrestamo(double VlrPrestamo) {
        this.VlrPrestamo = VlrPrestamo;
    }

    public String getTipocuenta() {
        return Tipocuenta;
    }

    public void setTipocuenta(String Tipocuenta) {
        this.Tipocuenta = Tipocuenta;
    }

    public String getTipoPrestamo() {
        return TipoPrestamo;
    }

    public void setTipoPrestamo(String TipoPrestamo) {
        this.TipoPrestamo = TipoPrestamo;
    }

    public String getDuracionMeses() {
        return DuracionMeses;
    }

    public void setDuracionMeses(String DuracionMeses) {
        this.DuracionMeses = DuracionMeses;
    }
    
    
    public double InteresAnual(){
    if(Tipocuenta.equals("Cuenta ahorro") && TipoPrestamo.equals("Prestamo hipotecario")){
    if(DuracionMeses.equals("36 meses"))
    {return 0.05f;}
    else if(DuracionMeses.equals("48 meses"))
    {return 0.07f;}
    else if(DuracionMeses.equals("56 meses"))
    {return 0.09f;}
    
    }
    
    if(Tipocuenta.equals("Cuenta corriente") && TipoPrestamo.equals("Prestamo libre inversion")){
    if(DuracionMeses.equals("24 meses"))
    {return 0.12f;}
    if(DuracionMeses.equals("36 meses"))
    {return 0.18f;}
     }
    
    return 0;
    
   }
    
    public float InteresTotal(){
    if(Tipocuenta.equals("Cuenta ahorro") && TipoPrestamo.equals("Prestamo hipotecario")){
    if(DuracionMeses.equals("36 meses"))
    {return (float) ((VlrPrestamo * 0.05f) * 36);} 
    if(DuracionMeses.equals("48 meses"))
    {return (float) ((VlrPrestamo * 0.07f) * 48);}
    if(DuracionMeses.equals("56 meses"))
    {return (float) ((VlrPrestamo * 0.09f) * 56);}
     }
    
    if(Tipocuenta.equals("Cuenta corriente") && TipoPrestamo.equals("Prestamo libre inversion")){
    if(DuracionMeses.equals("24 meses"))
    {return (float) ((VlrPrestamo * 0.12f) * 24);}
    if(DuracionMeses.equals("36 meses"))
    {return (float) ((VlrPrestamo * 0.18f) * 36);}
    
   }
    
    return 0;
    
    }
    
    public float CuotaMensual(){
    if(Tipocuenta.equals("Cuenta ahorro") && TipoPrestamo.equals("Prestamo hipotecario")){
    if(DuracionMeses.equals("36 meses"))
    {return (float) ((VlrPrestamo + InteresTotal()) / 36);}
    if(DuracionMeses.equals("48 meses"))
    {return (float) ((VlrPrestamo + InteresTotal()) / 48);}
    if(DuracionMeses.equals("56 meses"))
    {return (float) ((VlrPrestamo + InteresTotal()) / 56);} 
    
    }  
    
    if(Tipocuenta.equals("Cuenta corriente") && TipoPrestamo.equals("Prestamo libre inversion")){
    if(DuracionMeses.equals("24 meses"))
    {return (float) ((VlrPrestamo + InteresTotal()) / 24);}
    if(DuracionMeses.equals("36 meses"))
    {return (float) ((VlrPrestamo + InteresTotal()) / 36);}
    }
        
    return 0;   
        
    }
    
    public float TotalPrestamo(){
    if(Tipocuenta.equals("Cuenta ahorro") && TipoPrestamo.equals("Prestamo hipotecario")){
    if(DuracionMeses.equals("36 meses"))
    {return (float)VlrPrestamo + InteresTotal();}
    if(DuracionMeses.equals("48 meses"))
    {return (float) VlrPrestamo + InteresTotal();}
    if(DuracionMeses.equals("56 meses"))
    {return (float) VlrPrestamo + InteresTotal();} 
    
    } 
    
    if(Tipocuenta.equals("Cuenta corriente") && TipoPrestamo.equals("Prestamo libre inversion")){
    if(DuracionMeses.equals("24 meses"))
    {return (float)VlrPrestamo + InteresTotal();}
    if(DuracionMeses.equals("36 meses"))
    {return (float) VlrPrestamo + InteresTotal();}
    
    }
    
    return 0;
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
