package org.example.models;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;


    @Converter(autoApply = true)
    public  class EstadoEventoConverter implements AttributeConverter<EstadoEvento, String> {
        public EstadoEventoConverter() {
        }

        @Override
        public String convertToDatabaseColumn(EstadoEvento estado) {
            if (estado == null) return null;
            if (estado == EstadoEvento.EnProceso) return "En Proceso"; // Aquí agregamos el espacio para la BD
            return estado.name();
        }

        @Override
        public EstadoEvento convertToEntityAttribute(String dbData) {
            if (dbData == null) return null;
            // Si en la BD lee "En Proceso", lo transforma al Enum EnProceso de Java
            if (dbData.equals("En Proceso")) return EstadoEvento.EnProceso;
            return EstadoEvento.valueOf(dbData);
        }
    }

