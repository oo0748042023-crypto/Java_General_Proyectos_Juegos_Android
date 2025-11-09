package com.thomdev.calculadora_cientifica;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    TextView contP, contS;
    private boolean igual, inicio=true, operacion1, operacion2;
    private double memoria=0, resultado, valor, valor1, valor2, sin, cos, tan, acos, atan, asin, log;
    private String cadena, funciones, tipoOperacion;
    DecimalFormat df = new DecimalFormat("0.00");
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        contP = (TextView) findViewById(R.id.controlP);
        contS = (TextView) findViewById(R.id.controlS);
        //saldra la ejeucion de la respuesta
        contP.setInputType(InputType.TYPE_NULL);
        contS.setInputType(InputType.TYPE_NULL);
    }
    public void uno(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("1");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"1");
        }
    }

    public void dos(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("2");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"2");
        }
    }
    public void tres(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("3");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"3");
        }
    }
    public void cuatro(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("4");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"4");
        }
    }
    public void cinco(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("5");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"5");
        }
    }
    public void seis(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("6");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"6");
        }
    }
    public void siete(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("7");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"7");
        }
    }
    public void ocho(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("8");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"8");
        }
    }
    public void nueve(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("9");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"9");
        }
    }
    public void cero(View view){
        if (inicio == true){
            contP.setText("");
            contP.setText("0");
            inicio = false;
        } else {
            contP.setText(contP.getText()+"0");
        }
    }
    public void punto(View view){
        if (contP.getText().toString().contains(".")){

        }else {
            contP.setText(contP.getText()+".");
            inicio = false;
        }
    }
    //metodos de las funciones, sumas resta multiplicacion division...
    public void suma(View view){
        igual = true;
        inicio = true;
        if (operacion1 == true){
            valor1 = Double.parseDouble(contP.getText().toString());
            contS.setText(" ");
            contS.setText(contP.getText().toString()+"+");
            operacion1 = false;
        }else {
            if (operacion2 == true) {
                valor1 = Double.parseDouble(contP.getText().toString());
                contS.setText(" ");
                contS.setText(contP.getText().toString() + "+");
                operacion1 = false;
            }else {
                contS.setText(contP.getText()+"+");
                Operaciones(resultado, valor2);
            }
        }
        tipoOperacion = "+";
    }

    public void resta(View view){
        igual = true;
        inicio = true;
        if (operacion1 == true){
            valor1 = Double.parseDouble(contP.getText().toString());
            contS.setText(" ");
            contS.setText(contP.getText().toString()+"-");
            operacion1 = false;
        }else {
            if (operacion2 == true) {
                valor1 = Double.parseDouble(contP.getText().toString());
                contS.setText("" );
                contS.setText(contP.getText().toString() + "-");
                operacion1 = false;
            }else {
                contS.setText(contP.getText()+"-");
                Operaciones(resultado, valor2);
            }
        }
        tipoOperacion = "-";
    }
    public void producto(View view){
        igual = true;
        inicio = true;
        if (operacion1 == true){
            valor1 = Double.parseDouble(contP.getText().toString());
            contS.setText(" ");
            contS.setText(contP.getText().toString()+"*");
            operacion1 = false;
        }else {
            if (operacion2 == true) {
                valor1 = Double.parseDouble(contP.getText().toString());
                contS.setText(" ");
                contS.setText(contP.getText().toString() + "*");
                operacion1 = false;
            }else {
                contS.setText(contP.getText()+"*");
                Operaciones(resultado, valor2);
            }
        }
        tipoOperacion = "*";
    }
    public void division(View view){
        igual = true;
        inicio = true;
        if (operacion1 == true){
            valor1 = Double.parseDouble(contP.getText().toString());
            contS.setText(" ");
            contS.setText(contP.getText().toString()+"/");
            operacion1 = false;
        }else {
            if (operacion2 == true) {
                valor1 = Double.parseDouble(contP.getText().toString());
                contS.setText(" ");
                contS.setText(contP.getText().toString() + "/");
                operacion1 = false;
            }else {
                contS.setText(contP.getText()+"/");
                Operaciones(resultado, valor2);
            }
        }
        tipoOperacion = "/";
    }
//tipo de operaciones seran llamados como tipostring al presionar un boton de uno de ellos con sus paramtreso double valor 1 y 2
    public  void Operaciones(double valor1, double valor2){
        switch (tipoOperacion){
            case "p":
                resultado = Math.pow(valor1, valor2);
                contP.setText(resultado+" ");
                break;
            case "+":
                resultado = valor1 + valor2;
                contP.setText(resultado+" ");
                valor = Double.parseDouble(contP.getText().toString());
                break;
            case "-":
                resultado = valor1 - valor2;
                contP.setText(resultado+" ");
                valor = Double.parseDouble(contP.getText().toString());
                break;
            case "*":
                resultado = valor1 * valor2;
                contP.setText(resultado+" ");
                valor = Double.parseDouble(contP.getText().toString());
                break;
            case "/":
                if (valor2 == 0){
                    contP.setText(resultado+"Error");
                }
                resultado = valor1 / valor2;
                contP.setText(resultado+" ");
                valor = Double.parseDouble(contP.getText().toString());
                break;
            case "%":
                resultado = valor1 / valor2;
                break;
        }
    }
    public void igual(View view){
        inicio = true;
        if (igual == true){
            if (tipoOperacion == null){

            }else {
                valor2 = Double.parseDouble(contP.getText().toString());
                contS.setText(contS.getText().toString()+contP.getText().toString());
                Operaciones(valor1, valor2);
                igual = false;
            }
        } else {
            contS.setText(" ");
            Operaciones(valor1, valor2);
        }
    }
    //cambio signo es si tengo 1 me lo va convertir en negativo es de decir -2 a 2 valor absoluto
    public void cambiosigno(View view){
        double nu1=0, nu2, nu4=0;
        nu2 = Double.parseDouble(contP.getText().toString());
        nu4=nu1-nu2;
        contP.setText(nu4+"");

        //se puede simplificar
        //double n = Double.parseDouble(contP.getText().toString());
        //contP.setText(String.valueOf(-n));

    }
    //para borrar todo el boton al presionar
    public  void c(View view){
        contP.setText("0");
        contS.setText("");
        inicio = true;
        funciones = "";
        operacion1=true;
        operacion2=true;
        igual=true;
        valor =0;
        valor2=0;
        resultado=0;
    }
    // este para borrar uno por uno no de un solo como el metodo c
    public void retroceso(View view){
        if (contP.getText().length()>0){
            contP.setText(contP.getText().toString().substring(0, contP.getText().length()-1));

            if (contP.getText().length()==0){
                contP.setText("0");
                inicio=true;
            }
        }
    }
    //metodos trigonometricos
    public void cos(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" cos(" +valor+" )");
        cos = Math.cos(Math.PI*(valor)/180);
        contP.setText(df.format(cos));
    }
    public void sen(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" sin(" +valor+" )");
        sin = Math.sin(Math.PI*(valor)/180);
        contP.setText(df.format(sin));
    }
    public void tang(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" tang(" +valor+" )");
        tan = Math.tan(Math.PI*(valor)/180);
        contP.setText(df.format(tan));
    }
    public void acos(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" acos(" +valor+" )");
        acos = Math.acos(valor);
        contP.setText(df.format(acos));
    }
    public void asen(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" asen(" +valor+" )");
        asin = Math.asin(valor);
        contP.setText(df.format(asin));
    }
    public void atang(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" atang(" +valor+" )");
        atan = Math.atan(valor);
        contP.setText(df.format(atan));
    }
    public void menos1(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(valor +"^ -1 ");
        contP.setText(df.format(Math.pow(valor, -1))+" ");
    }
    public void potencia(View view){
        inicio = true;
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(valor + " ^ ");
        tipoOperacion="p";
        operacion1 = false;
        igual = false;
    }
    public void raizCuadrada(View view){
        valor = Double.parseDouble(contP.getText().toString());
        if (valor >= 0){
            contS.setText("√ ( "+valor+" )");
            contP.setText(df.format(Math.sqrt(valor)) +" ");
        }else {
            contP.setText("Error");
        }
    }
    public void log(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText(" log(" + valor+" )");
        log = Math.log10(valor);
        contP.setText(log+ " ");
    }
    public void pi(View view){
        String actual = contP.getText().toString();
        if (inicio || "0".equals(actual)){
            contP.setText(String.valueOf(Math.PI));
            inicio = false;
        }
        contP.setText(actual + String.valueOf(Math.PI));
    }
    public void porcentaje(View view){
        valor1 = Double.parseDouble(contP.getText().toString());
        contS.setText(valor1 + "%");
        contP.setText("");
        tipoOperacion = "%";
        //contP.setText(df.format(valor / 100));
    }
    public void ln(View view){
        valor = Double.parseDouble(contP.getText().toString());
        contS.setText("ln("+ valor + ")");
        contP.setText(df.format(Math.log(valor)));
    }
    public void factorial(View view){
        int n = Integer.parseInt(contP.getText().toString());
        if (n < 0){
            contP.setText("Error");
            return;
        }

        long fact = 1;
        for (int i = 1; i <= n; i++){
            fact *= i;
        }
        contS.setText(n + "!");
        contP.setText(String.valueOf(fact));
    }
    public void parIzqui(View view){
        contP.setText(contP.getText()+ "(");
    }

    public void parDerec(View view){
        contP.setText(contP.getText()+ ")");
    }
    // metodo salir para ya no estar en esta calculadora
    public void salir(View view){
        finish();
    }
    //recordemos que estos metodos llamremos con un onClick desde el archivo xml
}