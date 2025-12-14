package edu.usal.soapservice;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService
public class WebServiceSOAP {
// llamo al servicio
    //para cada

        @WebMethod
        public String sayHello(){
            return "Hola Mundo";
        }

        @WebMethod
        public int sumar(@WebParam(name = "valor_a") int a, int b){
            return a + b;
        }




}
