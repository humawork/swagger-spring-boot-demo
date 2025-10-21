package com.example.demo

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import java.util.UUID

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes(
    JsonSubTypes.Type(value = CarCreateInput::class, name = "car"),
    JsonSubTypes.Type(value = BikeCreateInput::class, name = "bike"),
)
sealed class VehicleCreateInput(
    val id: UUID,
    val name: String,
)

class BikeCreateInput(
    id: UUID,
    name: String,
) : VehicleCreateInput(id, name)

class CarCreateInput(
    id: UUID,
    name: String,
) : VehicleCreateInput(id, name)