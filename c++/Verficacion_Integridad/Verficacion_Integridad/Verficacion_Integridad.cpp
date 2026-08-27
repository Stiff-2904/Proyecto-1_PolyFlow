#include <iostream>
#include <fstream>
#include <string>
#include <sstream>
#include <vector>

using namespace std;

class Alert {
private:
    string station;
    string metric;
    string type;
    int value;

public:
    Alert(string st, string met, string ty) {
        station = st;
        metric = met;
        type = ty;
        value = assignValue(met);
    }

    int assignValue(string met) {
        if (met == "TEMP_MAX") return 10;
        if (met == "PRECIP_TOTAL") return 28;
        if (met == "VIENTO_MAX") return 30;
        if (met == "BATERIA_BAJA") return 48;
        return 0;
    }

    string getStation() { return station; }
    string getMetric() { return metric; }
    string getType() { return type; }
    int getValue() { return value; }
};

int calculateChecksum(vector<Alert>& alerts, ofstream& outputFile) {
    int checksum = 0;

    for (int i = 0; i < alerts.size(); i++) {
        int position = i + 1;
        int val = alerts[i].getValue();

        checksum = checksum + val;
        checksum = checksum ^ position;

        outputFile << "  Posicion " << position << ": "
            << alerts[i].getStation() << "|"
            << alerts[i].getMetric() << " = "
            << val << " | Checksum parcial: " << checksum << endl;
    }

    return checksum;
}

int main() {
    cout << "Iniciando verificacion de integridad" << endl;

    ifstream inputFile("alertas.txt");
    if (!inputFile.is_open()) {
        cerr << "Error: No se pudo abrir alertas.txt" << endl;
        return 1;
    }

    vector<Alert> alerts;
    string line;

    cout << "Leyendo alertas..." << endl;
    while (getline(inputFile, line)) {
        if (line.empty()) continue;

        stringstream ss(line);
        string station, metric, type;

        getline(ss, station, '|');
        getline(ss, metric, '|');
        getline(ss, type, '|');

        Alert alert(station, metric, type);
        alerts.push_back(alert);

        cout << "  Leida: " << station << " | " << metric << " | " << type << endl;
    }

    inputFile.close();

    ofstream outputFile("../../../resultado_final.txt");
    if (!outputFile.is_open()) {
        cerr << "Error: No se pudo crear resultado_final.txt" << endl;
        return 1;
    }

    outputFile << "Calculando checksum..." << endl;
    cout << "Calculando checksum..." << endl;

    int checksum = calculateChecksum(alerts, outputFile);

    outputFile << "Proceso completado." << endl;
    outputFile << "Total alertas: " << alerts.size() << endl;
    outputFile << "Checksum final: " << checksum << endl;
    outputFile << "Resultado guardado en: resultado_final.txt" << endl;

    outputFile.close();

    cout << "Proceso completado." << endl;
    cout << "Total alertas: " << alerts.size() << endl;
    cout << "Checksum final: " << checksum << endl;

    return 0;
}