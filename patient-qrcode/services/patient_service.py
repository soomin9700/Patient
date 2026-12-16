
import requests

from config import API_URL


def get_all_patients():
    """
    Récupère tous les patients depuis l'API Java.
    Retourne une liste de dictionnaires Python.
    """

    try:
        response = requests.get(API_URL, timeout=10)
        response.raise_for_status()

        data = response.json()

        patients = data.get("model", {}).get("patients")

        if not isinstance(patients, list):
            raise ValueError(
                "La réponse JSON ne contient pas une liste valide de patients."
            )

        return patients

    except requests.exceptions.RequestException as e:
        raise RuntimeError(f"Erreur API Java : {e}") from e

    except ValueError as e:
        raise RuntimeError(f"Réponse API invalide : {e}") from e
