
from services.qrcode_service import generate_patient_qrcode


def main():
    patient_id = 2

    created = generate_patient_qrcode(patient_id)

    if created:
        print(f"QR Code créé pour le patient {patient_id}")
    else:
        print(f"QR Code déjà existant pour le patient {patient_id}")


if __name__ == "__main__":
    main()
