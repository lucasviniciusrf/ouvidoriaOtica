import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { updateUser, getUserById } from "../services/api";

const EditUser = () => {

  const { id } = useParams();
  const navigator = useNavigate();

  const [nome, setNome] = useState("");
  const [comentario, setComentario] = useState("");

  // buscar dados do usuário
  useEffect(() => {
    getUserById(id)
      .then(response => {
        setNome(response.data.nome);
        setComentario(response.data.comentario);
      })
      .catch(error => {
        console.error(error);
      });
  }, [id]);

  const handleSubmit = (e) => {
    e.preventDefault();

    const user = {
      nome,
      comentario
    };

    updateUser(id, user)
      .then(() => {
        navigator("/");
      })
      .catch(error => {
        console.error(error);
      });
  };

  return (
    <div className="container">
      <h2 className="text-center">Edit User</h2>

      <form onSubmit={handleSubmit}>
        <div className="form-group mb-3">
          <p>Name</p>
          <input
            type="text"
            className="form-control"
            value={nome}
            onChange={(e) => setNome(e.target.value)}
          />
        </div>

        <div className="form-group mb-3">
          <p>Comentário</p>
          <textarea
            className="form-control"
            value={comentario}
            onChange={(e) => setComentario(e.target.value)}
            rows="4"
          />
        </div>

        <button type="submit" className="btn btn-success">
          Save Changes
        </button>
      </form>
    </div>
  );
};

export default EditUser;
