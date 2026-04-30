{\rtf1\ansi\ansicpg1252\cocoartf2759
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\paperw11900\paperh16840\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 public class ProjectorCinema implements ServeiReproductor \{\
    public void reproduir()                  \{ System.out.println("Projector: reproduint"); \}\
    public void aturar()                     \{ System.out.println("Projector: aturat"); \}\
    public void ajustarVolum(int nivell)     \{ System.out.println("So de sala: volum " + nivell); \}\
    public void activarSubtitols(String i)   \{ System.out.println("Projecci\'f3: subt\'edtols " + i); \}\
    public void enviarAlTelevisio()          \{ throw new UnsupportedOperationException("Projector \uc0\u8800  Chromecast"); \}\
    public void descarregarFitxer()          \{ throw new UnsupportedOperationException("Projector no descarrega"); \}\
\}}