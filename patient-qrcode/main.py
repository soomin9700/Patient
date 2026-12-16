
from services.patient_service import get_all_patients


def main():
    try:
        patients = get_all_patients()

        print(f"Nombre de patients récupérés : {len(patients)}")

        for patient in patients:
            print(
                f"ID : {patient['id']} | "
                f"Nom : {patient['nom']} | "
                f"Prénom : {patient['prenom']}"
            )

    except RuntimeError as e:
        print(e)


if __name__ == "__main__":
    main()
