
import requests
from config import API_URL


def main():
    try:
        response = requests.get(API_URL, timeout=10)

        response.raise_for_status()

        print("Connexion à l'API réussie !")
        print("Réponse JSON :")

        print(response.json())

    except requests.exceptions.RequestException as e:
        print(f"Erreur lors de l'appel API : {e}")

    except ValueError:
        print("La réponse reçue n'est pas un JSON valide.")


if __name__ == "__main__":
    main()
