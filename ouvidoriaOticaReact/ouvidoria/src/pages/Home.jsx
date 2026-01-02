import { Link, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import { getUser, deleteUser } from "../services/api";
import lapis from "../assets/lapis.jpg";
import trash from "../assets/trash.png";
import "../App.css";

const Home = () => {
  const navigator = useNavigate();

  const [users, setUsers] = useState([]);
  const [usuario, setUsuario] = useState(null);

  function comentarios() {
    navigator("/comentarios");
  }

  useEffect(() => {
    const usuarioSalvo = localStorage.getItem("usuarioLogado");

    if (usuarioSalvo) {
      setUsuario(JSON.parse(usuarioSalvo));
    }

    carregarUsuarios();
  }, []);

  async function carregarUsuarios() {
    try {
      const response = await getUser();
      setUsers(response.data);
    } catch (error) {
      console.error(error);
    }
  }

  async function handleDeleteUser(id) {
    try {
      await deleteUser(id);
      carregarUsuarios(); // atualiza a lista
    } catch (error) {
      console.error(error);
    }
  }

  if (!usuario) {
    return <p>Carregando...</p>;
  }

  return (
    <div>
      <button onClick={comentarios}>
        Comente!
      </button>

      {users.map((user) => (
        <div key={user.id} className="card">
          <div className="text">
            <p><strong>NOME:</strong> {user.nome}</p>
            <p><strong>COMENTÁRIO:</strong> {user.comentario}</p>

            <button className="lapis">
              <Link to={`/edit-user/${user.id}`}>
                <img src={lapis} width={20} alt="Editar" />
              </Link>
            </button>

            <button
              className="trash"
              onClick={() => handleDeleteUser(user.id)}
            >
              <img src={trash} width={20} alt="Deletar" />
            </button>

            <hr />
          </div>
        </div>
      ))}
    </div>
  );
};

export default Home;
