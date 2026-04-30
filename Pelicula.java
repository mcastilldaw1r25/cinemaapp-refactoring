{\rtf1\ansi\ansicpg1252\cocoartf2759
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\paperw11900\paperh16840\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.List;\
\
public class Pelicula \{\
    private String titol;\
    private int anyEstrena;\
    private double puntuacioMitjana;\
    private List<String> repartiment;\
\
    public Pelicula(String titol, int anyEstrena) \{\
        this.titol = titol;\
        this.anyEstrena = anyEstrena;\
    \}\
\
    public String getTitol()           \{ return titol; \}\
    public int getAnyEstrena()         \{ return anyEstrena; \}\
    public double getPuntuacioMitjana()\{ return puntuacioMitjana; \}\
    public List<String> getRepartiment()\{ return repartiment; \}\
\
    /** Carrega les dades des del sistema de fitxers */\
    public void carregarDesFitxerJSON(String rutaFitxer) \{\
        System.out.println("Carregant des de: " + rutaFitxer);\
    \}\
\
    /** Persisteix la pel\'b7l\'edcula a la base de dades */\
    public void desarABaseDades() \{\
        System.out.println("INSERT INTO pelicula VALUES ('" + titol + "')");\
    \}\
\
    /** Genera una fitxa t\'e8cnica en format HTML */\
    public String generarFitxaTecnicaHTML() \{\
        return "<html><body><h1>" + titol + " (" + anyEstrena + ")</h1></body></html>";\
    \}\
\
    /** Envia la fitxa per correu electr\'f2nic */\
    public void enviarFitxaPerEmail(String destinatari) \{\
        System.out.println("Enviant fitxa de '" + titol + "' a " + destinatari);\
    \}\
\
    /** Recalcula la puntuaci\'f3 mitjana */\
    public double recalcularPuntuacio(List<Integer> novesPuntuacions) \{\
        if (novesPuntuacions == null || novesPuntuacions.isEmpty()) return puntuacioMitjana;\
        double suma = 0;\
        for (int p : novesPuntuacions) suma += p;\
        puntuacioMitjana = suma / novesPuntuacions.size();\
        return puntuacioMitjana;\
    \}\
\}}