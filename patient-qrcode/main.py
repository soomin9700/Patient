
from services.patient_service import get_all_patients
from services.qrcode_service import generate_patient_qrcode


def main():
    try:
        patients = get_all_patients()

        print(f"{len(patients)} patient(s) récupéré(s).\n")

        created_count = 0
        existing_count = 0

        for patient in patients:
            patient_id = patient["id"]

            created = generate_patient_qrcode(patient_id)

            if created:
                print(f"[CREATED] Patient {patient_id}")
                created_count += 1
            else:
                print(f"[EXISTS]  Patient {patient_id}")
                existing_count += 1

        print("\n========== BILAN ==========")
        print(f"QR Codes créés       : {created_count}")
        print(f"QR Codes existants   : {existing_count}")
        print("===========================")

    except RuntimeError as e:
        print(f"Erreur : {e}")


if __name__ == "__main__":
    main()
