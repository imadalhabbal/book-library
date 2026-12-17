
import { useEffect, useState } from 'react'

type Book = {
  coverUrl: string | null
  id: number
  title: string
  isbn: string | null
  category: string | null
  totalCopies: number
  availableCopies: number
  authors: string[]
}

function App() {
  const [books, setBooks] = useState<Book[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    fetch('/api/v1/books')
        .then((res) => {
          if (!res.ok) throw new Error('HTTP ' + res.status)
          return res.json()
        })
        .then((data: Book[]) => setBooks(data))
        .catch((err: Error) => setError(err.message))
        .finally(() => setLoading(false))
  }, [])

    const handleDelete = (id: number) => {
        const safeId = Number(id)
        if (!Number.isInteger(safeId) || safeId <= 0) return
        if (!confirm('Delete this book?')) return

        fetch(`/api/v1/books/${safeId}`, { method: 'DELETE' })
            .then((res) => {
                if (!res.ok) throw new Error('HTTP ' + res.status)
                setBooks(books.filter((b) => b.id !== safeId))
            })
            .catch((err: Error) => setError(err.message))
    }
  if (loading) return <p>Loading...</p>
  if (error) return <p>Error: {error}</p>

  return (
      <main style={{ padding: 24, fontFamily: 'sans-serif' }}>
        <h1>📚 Book Library</h1>
        {books.length === 0 ? (
            <p>No books yet.</p>
        ) : (
            <table style={{ borderCollapse: 'collapse', width: '100%', textAlign: 'left' }}>
              <thead>
              <tr>
                <th align="left">Cover</th>
                <th align="left">Title</th>
                <th align="left">ISBN</th>
                <th align="left">Category</th>
                <th align="left">Available</th>
                <th align="left">Actions</th>
              </tr>
              </thead>
              <tbody>
              {books.map((book) => (
                  <tr key={book.id}>
                      <td>
                          {book.coverUrl ? (
                              <img src={book.coverUrl} alt={book.title} width={50} />
                          ) : (
                              <span>📕</span>
                          )}
                      </td>
                    <td>{book.title}</td>
                    <td>{book.isbn ?? '-'}</td>
                    <td>{book.category ?? '-'}</td>
                    <td>{book.availableCopies} / {book.totalCopies}</td>
                      <td><button onClick={() => handleDelete(book.id)}>Delete</button></td>
                  </tr>
              ))}
              </tbody>

            </table>
        )}
      </main>
  )
}

export default App
