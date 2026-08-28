package com.landslidealertai.data.mock

import com.landslidealertai.data.local.entities.*

object MockDataProvider {

    fun getInitialRiskZones(): List<RiskZoneEntity> {
        return listOf(
            // Arunachal Pradesh
            RiskZoneEntity(
                id = "LS-021",
                name = "Slope LS-021 (Tawang Pass)",
                latitude = 27.5861,
                longitude = 91.8590,
                riskScore = 87,
                riskLevel = "HIGH",
                rainfall = "HIGH (120mm/24h)",
                soilMoisture = "HIGH (85%)",
                groundMovement = "INCREASING",
                slope = "STEEP (42°)",
                affectedRoads = "NH-228, Tawang-Bomdila Highway",
                affectedVillages = "Lhobrang Village, Jang Village",
                distanceKm = 2.4
            ),
            RiskZoneEntity(
                id = "LS-022",
                name = "Slope LS-022 (Sela Tunnel Ridge)",
                latitude = 27.5020,
                longitude = 92.0980,
                riskScore = 94,
                riskLevel = "CRITICAL",
                rainfall = "EXTREME (185mm/24h)",
                soilMoisture = "SATURATED (96%)",
                groundMovement = "RAPID SLIP",
                slope = "VERY STEEP (48°)",
                affectedRoads = "Sela Pass Cut Road",
                affectedVillages = "Dirang Valley Outpost",
                distanceKm = 12.8
            ),
            RiskZoneEntity(
                id = "LS-023",
                name = "Slope LS-023 (Lumla River Slope)",
                latitude = 27.5210,
                longitude = 91.7120,
                riskScore = 48,
                riskLevel = "MODERATE",
                rainfall = "MODERATE (45mm/24h)",
                soilMoisture = "MODERATE (62%)",
                groundMovement = "STABLE",
                slope = "MODERATE (28°)",
                affectedRoads = "Lumla Feeder Road",
                affectedVillages = "Zemithang Settlement",
                distanceKm = 18.5
            ),
            // Assam
            RiskZoneEntity(
                id = "LS-024",
                name = "Slope LS-024 (Haflong Hill Slope)",
                latitude = 25.1667,
                longitude = 93.0167,
                riskScore = 72,
                riskLevel = "HIGH",
                rainfall = "HIGH (95mm/24h)",
                soilMoisture = "HIGH (78%)",
                groundMovement = "MODERATE CREEP",
                slope = "STEEP (36°)",
                affectedRoads = "NH-54E, Lumding-Silchar Hill Section",
                affectedVillages = "Lower Haflong, Bagetar Village",
                distanceKm = 8.5
            ),
            RiskZoneEntity(
                id = "LS-025",
                name = "Slope LS-025 (Karbi Anglong Ridge)",
                latitude = 26.0000,
                longitude = 93.5000,
                riskScore = 35,
                riskLevel = "LOW",
                rainfall = "LOW (22mm/24h)",
                soilMoisture = "NORMAL (40%)",
                groundMovement = "STABLE",
                slope = "GENTLE (18°)",
                affectedRoads = "NH-29, Diphu-Manja Road",
                affectedVillages = "Manja Village, Rongnihang",
                distanceKm = 24.2
            ),
            // Manipur
            RiskZoneEntity(
                id = "LS-026",
                name = "Slope LS-026 (Noney Railway Corridor)",
                latitude = 25.0167,
                longitude = 93.4667,
                riskScore = 91,
                riskLevel = "CRITICAL",
                rainfall = "EXTREME (170mm/24h)",
                soilMoisture = "SATURATED (92%)",
                groundMovement = "RAPID DEFORMATION",
                slope = "VERY STEEP (46°)",
                affectedRoads = "NH-37 (Imphal-Jiribam Highway), Tupul Station Approach",
                affectedVillages = "Tupul Yard, Marangching Village",
                distanceKm = 14.1
            ),
            RiskZoneEntity(
                id = "LS-027",
                name = "Slope LS-027 (Ukhrul Mountain Pass)",
                latitude = 25.1167,
                longitude = 94.3667,
                riskScore = 55,
                riskLevel = "MODERATE",
                rainfall = "MODERATE (52mm/24h)",
                soilMoisture = "MODERATE (58%)",
                groundMovement = "SLOW SHIFT",
                slope = "MODERATE (30°)",
                affectedRoads = "NH-202, Imphal-Ukhrul Highway",
                affectedVillages = "Hungpung Village, Shirui Hamlet",
                distanceKm = 31.0
            ),
            // Meghalaya
            RiskZoneEntity(
                id = "LS-028",
                name = "Slope LS-028 (Sohra Cliff Edge)",
                latitude = 25.2844,
                longitude = 91.7318,
                riskScore = 82,
                riskLevel = "CRITICAL",
                rainfall = "EXTREME (210mm/24h)",
                soilMoisture = "SATURATED (94%)",
                groundMovement = "CONTINUOUS SUBSIDENCE",
                slope = "PRECIPITOUS (52°)",
                affectedRoads = "SH-5, Cherrapunji-Shella Road",
                affectedVillages = "Nongriat, Mawsmai Village",
                distanceKm = 9.3
            ),
            RiskZoneEntity(
                id = "LS-029",
                name = "Slope LS-029 (East Khasi Hills)",
                latitude = 25.3500,
                longitude = 91.8500,
                riskScore = 45,
                riskLevel = "MODERATE",
                rainfall = "MODERATE (40mm/24h)",
                soilMoisture = "MODERATE (54%)",
                groundMovement = "STABLE",
                slope = "MODERATE (26°)",
                affectedRoads = "NH-106, Shillong Peak Link Road",
                affectedVillages = "Pynursla Outpost, Laitlyngkot",
                distanceKm = 16.7
            ),
            // Mizoram
            RiskZoneEntity(
                id = "LS-030",
                name = "Slope LS-030 (Aizawl Ridge Sector)",
                latitude = 23.7271,
                longitude = 92.7176,
                riskScore = 63,
                riskLevel = "HIGH",
                rainfall = "HIGH (88mm/24h)",
                soilMoisture = "HIGH (74%)",
                groundMovement = "MODERATE CREEP",
                slope = "STEEP (38°)",
                affectedRoads = "NH-54, Bawngkawn-Durtlang Road",
                affectedVillages = "Durtlang North, Laipuitlang",
                distanceKm = 6.8
            ),
            RiskZoneEntity(
                id = "LS-031",
                name = "Slope LS-031 (Lunglei South Slope)",
                latitude = 22.8833,
                longitude = 92.7333,
                riskScore = 28,
                riskLevel = "LOW",
                rainfall = "LOW (15mm/24h)",
                soilMoisture = "LOW (35%)",
                groundMovement = "STABLE",
                slope = "MODERATE (22°)",
                affectedRoads = "NH-302, Lunglei-Tlabung Road",
                affectedVillages = "Zotlang Village, Rahsi Veng",
                distanceKm = 42.5
            ),
            // Nagaland
            RiskZoneEntity(
                id = "LS-032",
                name = "Slope LS-032 (Kohima War Ridge)",
                latitude = 25.6700,
                longitude = 94.1100,
                riskScore = 76,
                riskLevel = "HIGH",
                rainfall = "HIGH (105mm/24h)",
                soilMoisture = "HIGH (80%)",
                groundMovement = "INCREASING TILT",
                slope = "STEEP (40°)",
                affectedRoads = "NH-2, Kohima-Dimapur Bypass",
                affectedVillages = "Dzuvuru Colony, Phesama Village",
                distanceKm = 5.4
            ),
            RiskZoneEntity(
                id = "LS-033",
                name = "Slope LS-033 (Mokokchung Hillside)",
                latitude = 26.3233,
                longitude = 94.5200,
                riskScore = 42,
                riskLevel = "MODERATE",
                rainfall = "MODERATE (38mm/24h)",
                soilMoisture = "MODERATE (48%)",
                groundMovement = "STABLE",
                slope = "MODERATE (25°)",
                affectedRoads = "NH-702D, Mokokchung-Mariani Road",
                affectedVillages = "Ungma Village, Mokokchung Village",
                distanceKm = 27.3
            ),
            // Sikkim
            RiskZoneEntity(
                id = "LS-034",
                name = "Slope LS-034 (Gangtok-Nathu La Highway)",
                latitude = 27.3314,
                longitude = 88.6138,
                riskScore = 88,
                riskLevel = "CRITICAL",
                rainfall = "EXTREME (155mm/24h)",
                soilMoisture = "SATURATED (90%)",
                groundMovement = "ACTIVE DEBRIS FLOW",
                slope = "VERY STEEP (45°)",
                affectedRoads = "Jawaharlal Nehru Road (NH-310), Gangtok-Sherathang",
                affectedVillages = "Chandmari, 7th Mile Settlement",
                distanceKm = 11.2
            ),
            RiskZoneEntity(
                id = "LS-035",
                name = "Slope LS-035 (Ravangla South Slope)",
                latitude = 27.3069,
                longitude = 88.3636,
                riskScore = 38,
                riskLevel = "LOW",
                rainfall = "LOW (25mm/24h)",
                soilMoisture = "MODERATE (42%)",
                groundMovement = "STABLE",
                slope = "MODERATE (24°)",
                affectedRoads = "Namchi-Ravangla State Highway",
                affectedVillages = "Kewzing Village, Barfung",
                distanceKm = 35.8
            ),
            // Tripura
            RiskZoneEntity(
                id = "LS-036",
                name = "Slope LS-036 (Jampui Hills North)",
                latitude = 24.0500,
                longitude = 92.2500,
                riskScore = 52,
                riskLevel = "MODERATE",
                rainfall = "MODERATE (48mm/24h)",
                soilMoisture = "MODERATE (56%)",
                groundMovement = "SLOW DRIFT",
                slope = "MODERATE (29°)",
                affectedRoads = "Vanghmun-Kanchanpur Road",
                affectedVillages = "Vanghmun Village, Phuldungsei",
                distanceKm = 21.6
            ),
            RiskZoneEntity(
                id = "LS-037",
                name = "Slope LS-037 (Dhalai Valley Slope)",
                latitude = 23.8433,
                longitude = 91.9633,
                riskScore = 31,
                riskLevel = "LOW",
                rainfall = "LOW (18mm/24h)",
                soilMoisture = "LOW (36%)",
                groundMovement = "STABLE",
                slope = "GENTLE (16°)",
                affectedRoads = "NH-8, Ambassa-Manu Link Road",
                affectedVillages = "Kulhai Village, Ambassa Ward 4",
                distanceKm = 38.0
            ),
            // Additional Arunachal Pradesh Zones
            RiskZoneEntity(
                id = "LS-038",
                name = "Slope LS-038 (Itanagar Foothills)",
                latitude = 27.0844,
                longitude = 93.6094,
                riskScore = 67,
                riskLevel = "HIGH",
                rainfall = "HIGH (92mm/24h)",
                soilMoisture = "HIGH (76%)",
                groundMovement = "SLOW SLUMP",
                slope = "STEEP (34°)",
                affectedRoads = "NH-415, Itanagar-Naharlagun Expressway",
                affectedVillages = "Ganga Village, Chimpu Sector",
                distanceKm = 7.9
            ),
            RiskZoneEntity(
                id = "LS-039",
                name = "Slope LS-039 (Pasighat River Bank)",
                latitude = 28.0667,
                longitude = 95.3333,
                riskScore = 24,
                riskLevel = "LOW",
                rainfall = "LOW (12mm/24h)",
                soilMoisture = "NORMAL (32%)",
                groundMovement = "STABLE",
                slope = "GENTLE (14°)",
                affectedRoads = "NH-515, Pasighat-Yingkiong Road",
                affectedVillages = "Miruk Village, Balek Settlement",
                distanceKm = 46.2
            )
        )
    }

    fun getInitialTasks(): List<TaskEntity> {
        return listOf(
            TaskEntity(
                taskId = "TSK-101",
                priority = 1,
                title = "Slope Inspection LS-021",
                zoneId = "LS-021",
                riskScore = 87,
                riskLevel = "HIGH",
                reason = "Increasing ground movement & severe tilt alarm",
                distanceKm = 2.4,
                status = "ASSIGNED",
                startTime = null,
                latitude = 27.5861,
                longitude = 91.8590
            ),
            TaskEntity(
                taskId = "TSK-102",
                priority = 2,
                title = "Verify Road Blockage (NH-228)",
                zoneId = "LS-021",
                riskScore = 87,
                riskLevel = "HIGH",
                reason = "Reported debris slip blocking 1 lane",
                distanceKm = 5.1,
                status = "ASSIGNED",
                startTime = null,
                latitude = 27.5810,
                longitude = 91.8510
            ),
            TaskEntity(
                taskId = "TSK-103",
                priority = 3,
                title = "Sensor Maintenance S-021",
                zoneId = "LS-021",
                riskScore = 87,
                riskLevel = "HIGH",
                reason = "Battery low (18%) & weak telemetry signal",
                distanceKm = 2.9,
                status = "ASSIGNED",
                startTime = null,
                latitude = 27.5875,
                longitude = 91.8610
            )
        )
    }

    fun getInitialSensors(): List<SensorEntity> {
        return listOf(
            SensorEntity(
                sensorId = "S-021",
                name = "Tilt Sensor S-021",
                type = "Inclinometer / Tilt",
                status = "WARNING",
                value = "+3.4° / hr displacement",
                latitude = 27.5865,
                longitude = 91.8595,
                batteryPercent = 18,
                signalStrength = "Weak",
                needsMaintenance = true
            ),
            SensorEntity(
                sensorId = "S-022",
                name = "Soil Moisture Sensor S-022",
                type = "Volumetric Water Content",
                status = "ONLINE",
                value = "81%",
                latitude = 27.5860,
                longitude = 91.8580,
                batteryPercent = 88,
                signalStrength = "Strong",
                needsMaintenance = false
            ),
            SensorEntity(
                sensorId = "S-023",
                name = "Rain Gauge Station S-023",
                type = "Tipping Bucket Rain Gauge",
                status = "ONLINE",
                value = "42 mm/hr",
                latitude = 27.5850,
                longitude = 91.8600,
                batteryPercent = 95,
                signalStrength = "Excellent",
                needsMaintenance = false
            ),
            SensorEntity(
                sensorId = "S-024",
                name = "Pore Pressure Sensor S-024",
                type = "Piezometer",
                status = "ONLINE",
                value = "68 kPa",
                latitude = 27.5870,
                longitude = 91.8570,
                batteryPercent = 74,
                signalStrength = "Good",
                needsMaintenance = false
            )
        )
    }

    fun getInitialAlerts(): List<AlertEntity> {
        return listOf(
            AlertEntity(
                alertId = "ALT-901",
                title = "CRITICAL LANDSLIDE WARNING",
                riskScore = 91,
                riskLevel = "CRITICAL",
                location = "Zone LS-021 (Tawang Pass Sector)",
                zoneId = "LS-021",
                factors = "Heavy rainfall (120mm/24h), High soil moisture (85%), Increasing tilt (+3.4deg/hr)",
                actionText = "Inspect slope immediately and enforce localized traffic detour on NH-228.",
                timestamp = System.currentTimeMillis() - 3600000,
                isCritical = true
            ),
            AlertEntity(
                alertId = "ALT-902",
                title = "ROAD CLOSURE NOTICE",
                riskScore = 87,
                riskLevel = "HIGH",
                location = "Sela Pass Cut Road",
                zoneId = "LS-022",
                factors = "Debris avalanche & active rockfall",
                actionText = "Avoid Road X. Follow local authority evacuation & detour instructions.",
                timestamp = System.currentTimeMillis() - 7200000,
                isCritical = false
            )
        )
    }
}
