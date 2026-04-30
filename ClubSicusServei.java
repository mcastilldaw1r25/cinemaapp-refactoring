{\rtf1\ansi\ansicpg1252\cocoartf2759
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\paperw11900\paperh16840\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 public class ClubSocisServei \{\
    private String jdbcUrl;\
    private String usuari;\
    private String contrasenya;\
\
    public ClubSocisServei(String jdbcUrl, String usuari, String contrasenya) \{\
        this.jdbcUrl = jdbcUrl;\
        this.usuari = usuari;\
        this.contrasenya = contrasenya;\
    \}\
\
    public boolean esSoci(int clientId) \{\
        // Simulaci\'f3: en producci\'f3 consultaria la base de dades\
        return clientId % 3 == 0;\
    \}\
\}}