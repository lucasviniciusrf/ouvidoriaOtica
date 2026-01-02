import { BrowserRouter, Routes, Route,  Navigate} from 'react-router-dom'
import Home from './pages/Home'
import Comentarios from './pages/Comentarios'
import EditUser from './pages/EditUser'




function App() {

  return (
   <BrowserRouter>
      <Routes>
        <Route path="/home" element={<Home />} />

        {/* redirecionamento */}
        <Route path="/" element={<Navigate to="/home" />} />
        <Route path="/comentarios" element={<Comentarios />} />
        {/* http://localhost:3000/edit-user */}
        <Route path="/edit-user/:id" element={<EditUser />} />        



      </Routes>
   </BrowserRouter>
  )
}

export default App
